# Windows dictation (System.Speech, en-US) of a wav file, one row per phrase: position s, length s, text.
# Used by verify-audio.mjs for a rough check that a cut track starts with its script.
# Usage: powershell -ExecutionPolicy Bypass -File tools/face2face/dictate.ps1 -Wav clip.wav
param([string]$Wav)
Add-Type -AssemblyName System.Speech
$e = New-Object System.Speech.Recognition.SpeechRecognitionEngine (New-Object Globalization.CultureInfo 'en-US')
$e.LoadGrammar((New-Object System.Speech.Recognition.DictationGrammar))
$e.SetInputToWaveFile($Wav)
$e.InitialSilenceTimeout = [TimeSpan]::FromSeconds(30); $e.EndSilenceTimeout = [TimeSpan]::FromSeconds(0.6)
while ($true) { try { $r = $e.Recognize() } catch { break }; if ($r -eq $null) { if ($e.AudioPosition -ge $e.AudioPosition) {}; break }; "{0:F1}`t{1:F1}`t{2}" -f $r.Audio.AudioPosition.TotalSeconds, $r.Audio.Duration.TotalSeconds, $r.Text }
