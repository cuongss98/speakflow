# Windows dictation (System.Speech, en-US) of a whole wav file with times: one row per phrase heard,
# start s, length s, text. build-practice.mjs uses it to find where a chosen sentence is in a track.
# Usage: powershell -ExecutionPolicy Bypass -File tools/face2face/dictate-timed.ps1 -Wav track.wav
param([string]$Wav)
Add-Type -AssemblyName System.Speech
$e = New-Object System.Speech.Recognition.SpeechRecognitionEngine (New-Object Globalization.CultureInfo 'en-US')
$e.LoadGrammar((New-Object System.Speech.Recognition.DictationGrammar))
$e.SetInputToWaveFile($Wav)
$e.BabbleTimeout = [TimeSpan]::FromSeconds(0); $e.InitialSilenceTimeout = [TimeSpan]::FromSeconds(0)
$e.EndSilenceTimeout = [TimeSpan]::FromSeconds(0.35)
$global:done = $false
Register-ObjectEvent $e SpeechRecognized -Action { $r = $Event.SourceEventArgs.Result; "{0:F2}`t{1:F2}`t{2}" -f $r.Audio.AudioPosition.TotalSeconds, $r.Audio.Duration.TotalSeconds, $r.Text | Out-Host } | Out-Null
Register-ObjectEvent $e RecognizeCompleted -Action { $global:done = $true } | Out-Null
$e.RecognizeAsync([System.Speech.Recognition.RecognizeMode]::Multiple)
while (-not $global:done) { Start-Sleep -Milliseconds 200 }
