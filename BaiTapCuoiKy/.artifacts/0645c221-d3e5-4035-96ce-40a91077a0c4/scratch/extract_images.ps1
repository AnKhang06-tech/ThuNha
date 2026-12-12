Add-Type -AssemblyName System.IO.Compression.FileSystem
$path = "C:\Users\PC\Downloads\BaoCao2_LTTD.docx"
$tempDir = "C:\Users\PC\Downloads\temp_docx_images"
$outDir = "C:\Users\PC\BaiTapCuoiKy\.artifacts\0645c221-d3e5-4035-96ce-40a91077a0c4\scratch\images"
if (Test-Path $tempDir) { Remove-Item -Recurse -Force $tempDir }
if (!(Test-Path $outDir)) { New-Item -ItemType Directory -Path $outDir }

[System.IO.Compression.ZipFile]::ExtractToDirectory($path, $tempDir)
$mediaDir = Join-Path $tempDir "word\media"
if (Test-Path $mediaDir) {
    Copy-Item "$mediaDir\*" $outDir
    Write-Host "Extracted images to $outDir"
}
Remove-Item -Recurse -Force $tempDir
