# Packs every file of the project (except archives/ itself) into independent zip files
# of at most $MaxBytes each, in archives/. Every entry sits under "<Prefix>/", so selecting all
# zips and extracting them together (7-Zip / WinRAR "Extract Here") rebuilds the project folder.
# A file bigger than the limit (app/libs/sherpa-onnx-*.aar, 58 MB, does not compress) is cut
# into byte parts "<name>.partN" spread over several zips; GHEP-FILE-AAR.cmd (put next to the
# project folder, outside it) or restore.ps1 joins them again.
#
# Usage:   powershell -ExecutionPolicy Bypass -File tools/make-archives.ps1 [-Root .] [-MaxBytes 58000000]
# Restore: put all zips + restore.ps1 in one folder, then
#          powershell -ExecutionPolicy Bypass -File restore.ps1 -Target <folder to restore into>
param(
    [string]$Root = (Get-Location).Path,
    [long]$MaxBytes = 58000000,
    [string]$Prefix = "speakflow-master",
    # Top-level folders left out: the output folder and raw coursebook sources (git-ignored).
    [string[]]$Exclude = @("archives", "Collins Workplace English", "Speak Now 2", "Speak Now 3", "Speaking Naturally")
)
$ErrorActionPreference = "Stop"
Add-Type -AssemblyName System.IO.Compression, System.IO.Compression.FileSystem

$Root = (Resolve-Path $Root).Path
$out = Join-Path $Root "archives"
if (Test-Path $out) { Remove-Item (Join-Path $out "speakflow-*.zip"), (Join-Path $out "restore.ps1"), (Join-Path $out "MANIFEST.txt"), (Join-Path $out "HUONG-DAN-GIAI-NEN.txt") -ErrorAction SilentlyContinue }
New-Item -ItemType Directory -Force $out | Out-Null
$partLimit = $MaxBytes - 1000000  # leave room for zip headers

# --- collect files as (relative path, source, offset, length) chunks
$chunks = New-Object System.Collections.Generic.List[object]
$split = New-Object System.Collections.Generic.List[object]
$skip = @($Exclude | ForEach-Object { (Join-Path $Root $_) + "\" })
$files = Get-ChildItem $Root -Recurse -File -Force |
    Where-Object { $p = $_.FullName; -not ($skip | Where-Object { $p.StartsWith($_, [StringComparison]::OrdinalIgnoreCase) }) } |
    Sort-Object FullName
foreach ($f in $files) {
    $rel = $f.FullName.Substring($Root.Length + 1).Replace("\", "/")
    if ($f.Length -le $partLimit) {
        $chunks.Add([pscustomobject]@{ Entry = "$Prefix/$rel"; Source = $f.FullName; Offset = 0L; Length = $f.Length })
    } else {
        $n = [math]::Ceiling($f.Length / $partLimit)
        $split.Add([pscustomobject]@{ Rel = $rel; Parts = $n })
        for ($i = 0; $i -lt $n; $i++) {
            $off = [long]$i * $partLimit
            $len = [math]::Min([long]$partLimit, $f.Length - $off)
            $chunks.Add([pscustomobject]@{ Entry = "$Prefix/$rel.part$($i + 1)"; Source = $f.FullName; Offset = $off; Length = $len })
        }
    }
}

# --- pack greedily in path order (sizes before compression: a zip is never much bigger)
$groups = New-Object System.Collections.Generic.List[object]
$cur = New-Object System.Collections.Generic.List[object]; $size = 0L
foreach ($c in $chunks) {
    if ($cur.Count -gt 0 -and $size + $c.Length + 1000 * ($cur.Count + 1) -gt $partLimit) {
        $groups.Add($cur); $cur = New-Object System.Collections.Generic.List[object]; $size = 0L
    }
    $cur.Add($c); $size += $c.Length
}
if ($cur.Count -gt 0) { $groups.Add($cur) }

# Double-click helper that joins the split files after a plain "extract all" (cmd: no diacritics).
$cmd = New-Object System.Text.StringBuilder
[void]$cmd.AppendLine("@echo off")
[void]$cmd.AppendLine("rem Ghep lai cac file lon bi cat thanh .partN khi nen zip. Chay sau khi giai nen tat ca zip.")
[void]$cmd.AppendLine("cd /d `"%~dp0$Prefix`" || (echo Khong tim thay thu muc $Prefix canh file nay. & pause & exit /b 1)")
foreach ($sp in $split) {
    $w = $sp.Rel.Replace("/", "\")
    $parts = (1..$sp.Parts | ForEach-Object { "`"$w.part$_`"" }) -join "+"
    [void]$cmd.AppendLine("if exist `"$w`" if not exist `"$w.part1`" (echo Da co san: $w & goto next_$($split.IndexOf($sp)))")
    foreach ($i in 1..$sp.Parts) {
        [void]$cmd.AppendLine("if not exist `"$w.part$i`" (echo Thieu $w.part$i - hay giai nen du tat ca file zip. & pause & exit /b 1)")
    }
    [void]$cmd.AppendLine("copy /b $parts `"$w`" >nul || (echo Loi khi ghep $w & pause & exit /b 1)")
    [void]$cmd.AppendLine("del " + ((1..$sp.Parts | ForEach-Object { "`"$w.part$_`"" }) -join " "))
    [void]$cmd.AppendLine("echo Da ghep xong: $w")
    [void]$cmd.AppendLine(":next_$($split.IndexOf($sp))")
}
[void]$cmd.AppendLine("pause")
$cmdBytes = [Text.Encoding]::ASCII.GetBytes($cmd.ToString().Replace("`r`n", "`n").Replace("`n", "`r`n"))

$noCompress = @(".ogg", ".mp4", ".mp3", ".aar", ".jar", ".png", ".jpg", ".webp", ".zip")
$manifest = New-Object System.Text.StringBuilder
$buffer = New-Object byte[] (4MB)
for ($g = 0; $g -lt $groups.Count; $g++) {
    $name = "speakflow-{0:D2}.zip" -f ($g + 1)
    $zipPath = Join-Path $out $name
    $zip = [IO.Compression.ZipFile]::Open($zipPath, "Create")
    try {
        if ($g -eq 0 -and $split.Count -gt 0) {
            $e = $zip.CreateEntry("GHEP-FILE-AAR.cmd", "Optimal")
            $w = $e.Open(); try { $w.Write($cmdBytes, 0, $cmdBytes.Length) } finally { $w.Dispose() }
        }
        foreach ($c in $groups[$g]) {
            $ext = [IO.Path]::GetExtension(($c.Entry -replace "\.part\d+$", "")).ToLowerInvariant()
            $level = if ($noCompress -contains $ext) { "NoCompression" } else { "Optimal" }
            $entry = $zip.CreateEntry($c.Entry, $level)
            $dst = $entry.Open(); $src = [IO.File]::OpenRead($c.Source)
            try {
                [void]$src.Seek($c.Offset, "Begin")
                $left = $c.Length
                while ($left -gt 0) {
                    $r = $src.Read($buffer, 0, [int][math]::Min($buffer.Length, $left))
                    if ($r -le 0) { throw "unexpected end of $($c.Source)" }
                    $dst.Write($buffer, 0, $r); $left -= $r
                }
            } finally { $src.Dispose(); $dst.Dispose() }
            [void]$manifest.AppendLine("$name`t$($c.Length)`t$($c.Entry)")
        }
    } finally { $zip.Dispose() }
    $len = (Get-Item $zipPath).Length
    if ($len -ge $MaxBytes) { throw "$name is $len bytes (limit $MaxBytes)" }
    "{0}  {1,6:N1} MB  {2} files" -f $name, ($len / 1MB), $groups[$g].Count
}

# --- hashes of the original files, used by restore.ps1 to check the result
[void]$manifest.AppendLine("")
foreach ($f in $files) {
    $rel = $f.FullName.Substring($Root.Length + 1).Replace("\", "/")
    [void]$manifest.AppendLine("SHA256`t$((Get-FileHash $f.FullName -Algorithm SHA256).Hash)`t$Prefix/$rel")
}
[IO.File]::WriteAllText((Join-Path $out "MANIFEST.txt"), $manifest.ToString(), [Text.UTF8Encoding]::new($false))

$restore = @'
# Restores the project from speakflow-*.zip in this folder: extracts every zip into -Target,
# joins "<file>.partN" pieces back into <file>, then checks SHA-256 against MANIFEST.txt.
param([Parameter(Mandatory = $true)][string]$Target)
$ErrorActionPreference = "Stop"
Add-Type -AssemblyName System.IO.Compression.FileSystem
New-Item -ItemType Directory -Force $Target | Out-Null
$Target = (Resolve-Path $Target).Path
foreach ($z in Get-ChildItem $PSScriptRoot -Filter "speakflow-*.zip" | Sort-Object Name) {
    $zip = [IO.Compression.ZipFile]::OpenRead($z.FullName)
    try {
        foreach ($e in $zip.Entries) {
            $dst = Join-Path $Target ($e.FullName -replace "/", "\")
            New-Item -ItemType Directory -Force (Split-Path $dst) | Out-Null
            [IO.Compression.ZipFileExtensions]::ExtractToFile($e, $dst, $true)
        }
    } finally { $zip.Dispose() }
}
$parts = Get-ChildItem $Target -Recurse -File | Where-Object Name -match "\.part1$"
foreach ($p in $parts) {
    $base = $p.FullName -replace "\.part1$", ""
    $out = [IO.File]::Create($base)
    try {
        for ($i = 1; Test-Path "$base.part$i"; $i++) {
            $in = [IO.File]::OpenRead("$base.part$i"); try { $in.CopyTo($out) } finally { $in.Dispose() }
        }
    } finally { $out.Dispose() }
    for ($i = 1; Test-Path "$base.part$i"; $i++) { Remove-Item "$base.part$i" }
}
$bad = 0; $n = 0
foreach ($line in Get-Content (Join-Path $PSScriptRoot "MANIFEST.txt") -Encoding UTF8) {
    if ($line -notmatch "^SHA256`t") { continue }
    $f = $line.Split("`t"); $n++
    $path = Join-Path $Target ($f[2] -replace "/", "\")
    if (-not (Test-Path -LiteralPath $path) -or (Get-FileHash -LiteralPath $path -Algorithm SHA256).Hash -ne $f[1]) { $bad++; "BAD  $($f[2])" }
}
"$n files checked, $bad bad"
if ($bad) { exit 1 }
'@
[IO.File]::WriteAllText((Join-Path $out "restore.ps1"), $restore, [Text.UTF8Encoding]::new($true))
$zipList = (1..$groups.Count | ForEach-Object { "  speakflow-{0:D2}.zip" -f $_ }) -join "`r`n"
$splitNote = if ($split.Count -gt 0) {
    "`r`nCó file lớn bị cắt thành nhiều phần (.part1, .part2...). Sau khi giải nén, chạy GHEP-FILE-AAR.cmd`r`n(nằm cạnh thư mục $Prefix) để ghép lại, hoặc dùng Cách 2 (tự ghép).`r`n"
} else { "" }
$guide = @"
HƯỚNG DẪN GIẢI NÉN DỰ ÁN $Prefix
==================================

Bộ nén gồm $($groups.Count) file zip độc lập (mỗi file < $([math]::Floor($MaxBytes / 1000000)) MB), $($files.Count) file dự án:
$zipList
  MANIFEST.txt   (danh sách file + mã SHA-256 để kiểm tra)
  restore.ps1    (script giải nén + kiểm tra tự động)

Mỗi file zip giải nén riêng được, không cần đủ bộ mới mở. Nhưng phải giải nén ĐỦ TẤT CẢ
mới có dự án hoàn chỉnh. Mọi file đều nằm trong thư mục "$Prefix/".

CÁCH 1 - Giải nén bằng tay (7-Zip, WinRAR hoặc Windows Explorer)
-----------------------------------------------------------------
1. Chép tất cả file speakflow-*.zip vào cùng một thư mục, ví dụ D:\work\
2. Chọn tất cả file zip > chuột phải > 7-Zip > "Extract Here"
   (WinRAR: "Extract Here"; Windows Explorer: giải nén từng file vào CÙNG thư mục D:\work\).
3. Nếu được hỏi ghi đè thì chọn "Yes to All" (chỉ trùng thư mục, không trùng file).
4. Kết quả: D:\work\$Prefix\ là dự án đầy đủ.
$splitNote
CÁCH 2 - Dùng script (tự kiểm tra từng file)
--------------------------------------------
1. Chép tất cả file zip + restore.ps1 + MANIFEST.txt vào cùng một thư mục.
2. Mở PowerShell trong thư mục đó và chạy:
     powershell -ExecutionPolicy Bypass -File restore.ps1 -Target D:\work
3. Script giải nén tất cả, ghép file bị cắt (nếu có), rồi so SHA-256 với MANIFEST.txt.
   Dòng cuối phải là "... files checked, 0 bad". Nếu có dòng BAD thì file zip bị hỏng
   hoặc thiếu, hãy chép lại file zip đó.

SAU KHI GIẢI NÉN
----------------
- Mở thư mục $Prefix bằng Android Studio (File > Open).
- Các thư mục giáo trình gốc (PDF/mp3, chỉ dùng cá nhân) KHÔNG có trong bộ nén:
  $($Exclude -join ", ").
  App không cần chúng để build; dữ liệu bài học đã nằm trong app/src/main/assets/.
"@
[IO.File]::WriteAllText((Join-Path $out "HUONG-DAN-GIAI-NEN.txt"), $guide.Replace("`r`n", "`n").Replace("`n", "`r`n"), [Text.UTF8Encoding]::new($true))
"done: $($groups.Count) zips, $($files.Count) files"
