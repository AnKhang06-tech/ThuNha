$path = "C:\Users\PC\Downloads\BaoCao2_LTTD.docx"
if (Test-Path $path) {
    Write-Host "File exists!"
    $tempDir = "C:\Users\PC\Downloads\temp_docx"
    $zipPath = "C:\Users\PC\Downloads\BaoCao2_LTTD.zip"
    if (Test-Path $tempDir) { Remove-Item -Recurse -Force $tempDir }
    if (Test-Path $zipPath) { Remove-Item -Force $zipPath }

    Copy-Item $path $zipPath
    Expand-Archive -Path $zipPath -DestinationPath $tempDir
    Remove-Item -Force $zipPath

    $xmlPath = Join-Path $tempDir "word\document.xml"
    if (Test-Path $xmlPath) {
        $content = Get-Content $xmlPath -Raw
        $matches = [System.Text.RegularExpressions.Regex]::Matches($content, '<w:t[^>]*>(.*?)</w:t>')
        foreach($m in $matches) {
            Write-Output $m.Groups[1].Value
        }
    }
    Remove-Item -Recurse -Force $tempDir
} else {
    Write-Host "File does not exist."
}
