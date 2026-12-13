# OCR of the scanned Collins Workplace English PDFs with the Windows OCR engine (en-US), no extra install.
# Writes ocr/pNNN.txt (plain lines) and ocr/pNNN.tsv (one word per row: line, x0, y0, x1, y1, text; page width 2000 px).
# Usage: powershell -ExecutionPolicy Bypass -File tools/workplace/ocr-pdf.ps1 -Pdf "Collins Workplace English/1/book.pdf" -OutDir tools/workplace/ocr1
param([string]$Pdf, [string]$OutDir, [int]$First = 1, [int]$Last = 0, [int]$Width = 2000)
$ErrorActionPreference = 'Stop'
Add-Type -AssemblyName System.Runtime.WindowsRuntime
$null = [Windows.Data.Pdf.PdfDocument, Windows.Data.Pdf, ContentType = WindowsRuntime]
$null = [Windows.Storage.StorageFile, Windows.Storage, ContentType = WindowsRuntime]
$null = [Windows.Media.Ocr.OcrEngine, Windows.Foundation, ContentType = WindowsRuntime]
$null = [Windows.Graphics.Imaging.BitmapDecoder, Windows.Graphics, ContentType = WindowsRuntime]
$null = [Windows.Storage.Streams.InMemoryRandomAccessStream, Windows.Storage.Streams, ContentType = WindowsRuntime]
$asTask = ([System.WindowsRuntimeSystemExtensions].GetMethods() | Where-Object { $_.Name -eq 'AsTask' -and $_.GetParameters().Count -eq 1 -and $_.GetParameters()[0].ParameterType.Name -eq 'IAsyncOperation`1' })[0]
$asTaskA = ([System.WindowsRuntimeSystemExtensions].GetMethods() | Where-Object { $_.Name -eq 'AsTask' -and $_.GetParameters().Count -eq 1 -and $_.GetParameters()[0].ParameterType.Name -eq 'IAsyncAction' })[0]
function Await($op, [type]$t) { $task = $asTask.MakeGenericMethod($t).Invoke($null, @($op)); $task.Wait(); $task.Result }
function AwaitA($op) { $asTaskA.Invoke($null, @($op)).Wait() }

New-Item -ItemType Directory -Force $OutDir | Out-Null
$file = Await ([Windows.Storage.StorageFile]::GetFileFromPathAsync((Resolve-Path $Pdf).Path)) ([Windows.Storage.StorageFile])
$doc = Await ([Windows.Data.Pdf.PdfDocument]::LoadFromFileAsync($file)) ([Windows.Data.Pdf.PdfDocument])
$n = [int]$doc.PageCount
if ($Last -le 0 -or $Last -gt $n) { $Last = $n }
Write-Output "pages=$n"
$null = [Windows.Globalization.Language, Windows.Globalization, ContentType = WindowsRuntime]
$lang = [Windows.Globalization.Language]::new('en-US')
$engine = [Windows.Media.Ocr.OcrEngine]::TryCreateFromLanguage($lang)
if (-not $engine) { throw 'no en-US OCR engine' }
for ($i = $First; $i -le $Last; $i++) {
    $page = $doc.GetPage($i - 1)
    $opt = New-Object Windows.Data.Pdf.PdfPageRenderOptions
    $opt.DestinationWidth = [uint32]$Width
    $stream = New-Object Windows.Storage.Streams.InMemoryRandomAccessStream
    AwaitA ($page.RenderToStreamAsync($stream, $opt))
    $dec = Await ([Windows.Graphics.Imaging.BitmapDecoder]::CreateAsync($stream)) ([Windows.Graphics.Imaging.BitmapDecoder])
    $bmp = Await ($dec.GetSoftwareBitmapAsync()) ([Windows.Graphics.Imaging.SoftwareBitmap])
    $res = Await ($engine.RecognizeAsync($bmp)) ([Windows.Media.Ocr.OcrResult])
    $lines = $res.Lines | ForEach-Object { $_.Text }
    $txt = ($lines -join "`n")
    [IO.File]::WriteAllText((Join-Path $OutDir ('p{0:D3}.txt' -f $i)), $txt, (New-Object Text.UTF8Encoding $false))
    $li = 0; $tsv = foreach ($ln in $res.Lines) { $li++; foreach ($w in $ln.Words) { $r = $w.BoundingRect; "{0}`t{1}`t{2}`t{3}`t{4}`t{5}" -f $li, [int]$r.X, [int]$r.Y, [int]($r.X + $r.Width), [int]($r.Y + $r.Height), $w.Text } }
    [IO.File]::WriteAllText((Join-Path $OutDir ('p{0:D3}.tsv' -f $i)), ($tsv -join "`n"), (New-Object Text.UTF8Encoding $false))
    $page.Dispose(); $stream.Dispose()
    Write-Output ("p{0} lines={1}" -f $i, $lines.Count)
}
