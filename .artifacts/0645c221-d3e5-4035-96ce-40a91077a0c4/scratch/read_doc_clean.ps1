Add-Type -AssemblyName System.IO.Compression.FileSystem
$path = "C:\Users\PC\Downloads\BaoCao2_LTTD.docx"
$tempDir = "C:\Users\PC\Downloads\temp_docx_clean"
if (Test-Path $tempDir) { Remove-Item -Recurse -Force $tempDir }
[System.IO.Compression.ZipFile]::ExtractToDirectory($path, $tempDir)
$mediaDir = Join-Path $tempDir "word\media"
if (Test-Path $mediaDir) {
    $files = Get-ChildItem $mediaDir
    foreach ($f in $files) {
        Write-Output $f.Name
    }
} else {
    Write-Host "No media dir found"
}
Remove-Item -Recurse -Force $tempDir
