# Finds the spoken labels "Recording 2 point 3" that face2face puts before each track on its CDs, with the
# Windows speech recognizer (System.Speech, en-US, no install) and a grammar of the labels only.
# Prints one row per label heard: start s, length s, confidence, text. build-content.mjs keeps the short,
# confident ones that make a running sequence.
# Usage: powershell -ExecutionPolicy Bypass -File tools/face2face/find-marks.ps1 -Wav cd.wav -Cd 1 -Max 30 > tools/face2face/marks/elem1.tsv
# (cd.wav: the CD mp3 as 16 kHz mono wav, e.g. ffmpeg -i CD1.mp3 -ac 1 -ar 16000 cd.wav)
param([string]$Wav, [int]$Cd, [int]$Max = 80)
Add-Type -AssemblyName System.Speech
$SR = [System.Speech.Recognition.SrgsGrammar.SrgsRuleRef]
$e = New-Object System.Speech.Recognition.SpeechRecognitionEngine (New-Object Globalization.CultureInfo 'en-US')
$ch = New-Object System.Speech.Recognition.Choices
for ($u = 0; $u -le 15; $u++) { for ($t = 1; $t -le $Max; $t++) { $ch.Add("recording $u point $t") } }
$gb = New-Object System.Speech.Recognition.GrammarBuilder
$gb.AppendWildcard(); $gb.Append($ch); $gb.AppendWildcard()
$e.LoadGrammar((New-Object System.Speech.Recognition.Grammar $gb))
$e.SetInputToWaveFile($Wav)
$e.BabbleTimeout = [TimeSpan]::FromSeconds(0); $e.InitialSilenceTimeout = [TimeSpan]::FromSeconds(0)
$global:done = $false
Register-ObjectEvent $e SpeechRecognized -Action { $r = $Event.SourceEventArgs.Result; "{0:F2}`t{1:F2}`t{2:F2}`t{3}" -f $r.Audio.AudioPosition.TotalSeconds, $r.Audio.Duration.TotalSeconds, $r.Confidence, $r.Text | Out-Host } | Out-Null
Register-ObjectEvent $e RecognizeCompleted -Action { $global:done = $true } | Out-Null
$e.RecognizeAsync([System.Speech.Recognition.RecognizeMode]::Multiple)
while (-not $global:done) { Start-Sleep -Milliseconds 200 }
