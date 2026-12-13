# Converts the Speak Now 3 Office files that Node cannot read directly:
#   - "Speak Now 3 - Class Audio Script.doc" (Word 97)  -> _extracted/audio-script.docx
#   - "Speak Now 3 - Grammar Presentations/*.ppt"       -> _extracted/grammar/<name>.txt
# Needs Microsoft Word and PowerPoint (COM). Files are opened read-only; the output
# stays inside the (git-ignored) "Speak Now 3" folder.
# Usage: powershell -ExecutionPolicy Bypass -File tools/speaknow3/extract-office.ps1 [projectRoot]
param([string]$Root = (Get-Location).Path)

$src = Join-Path $Root "Speak Now 3"
$out = Join-Path $src "_extracted"
$grammarOut = Join-Path $out "grammar"
New-Item -ItemType Directory -Force $grammarOut | Out-Null

$word = New-Object -ComObject Word.Application
try {
    $word.Visible = $false
    $word.DisplayAlerts = 0  # wdAlertsNone: a hidden dialog would block the script forever
    # FileName, ConfirmConversions = false, ReadOnly = true, AddToRecentFiles = false
    $doc = $word.Documents.Open((Join-Path $src "Speak Now 3 - Class Audio Script.doc"), $false, $true, $false)
    $doc.SaveAs2((Join-Path $out "audio-script.docx"), 16)  # 16 = wdFormatDocumentDefault (.docx)
    $doc.Close($false)
} finally { $word.Quit() }

$ppt = New-Object -ComObject PowerPoint.Application
try {
    $ppt.DisplayAlerts = 1  # ppAlertsNone
    foreach ($f in Get-ChildItem (Join-Path $src "Speak Now 3 - Grammar Presentations") -Filter *.ppt) {
        # ReadOnly, Untitled = false, WithWindow = false
        $p = $ppt.Presentations.Open($f.FullName, $true, $false, $false)
        $sb = New-Object System.Text.StringBuilder
        foreach ($s in $p.Slides) {
            [void]$sb.AppendLine("--- slide $($s.SlideIndex)")
            foreach ($sh in $s.Shapes) {
                if ($sh.HasTextFrame -and $sh.TextFrame.HasText) {
                    [void]$sb.AppendLine($sh.TextFrame.TextRange.Text.Replace("`r", "`n").Replace([string][char]11, "`n"))
                } elseif ($sh.HasTable) {
                    foreach ($r in 1..$sh.Table.Rows.Count) {
                        $cells = foreach ($c in 1..$sh.Table.Columns.Count) { $sh.Table.Cell($r, $c).Shape.TextFrame.TextRange.Text }
                        [void]$sb.AppendLine(($cells -join " | "))
                    }
                }
            }
        }
        $p.Close()
        [IO.File]::WriteAllText((Join-Path $grammarOut "$($f.BaseName).txt"), $sb.ToString(), [Text.UTF8Encoding]::new($false))
    }
} finally { $ppt.Quit() }

Get-ChildItem $out -Recurse -File | Select-Object Length, FullName
