Add-Type -AssemblyName System.IO.Compression.FileSystem
$path = "C:\Users\PC\Downloads\BaoCao2_LTTD.docx"
$tempDir = "C:\Users\PC\Downloads\temp_docx_admin"
if (Test-Path $tempDir) { Remove-Item -Recurse -Force $tempDir }
[System.IO.Compression.ZipFile]::ExtractToDirectory($path, $tempDir)
$xmlPath = Join-Path $tempDir "word\document.xml"
if (Test-Path $xmlPath) {
    [xml]$xml = Get-Content $xmlPath -Raw
    $nsManager = New-Object System.Xml.XmlNamespaceManager($xml.NameTable)
    $nsManager.AddNamespace("w", "http://schemas.openxmlformats.org/wordprocessingml/2006/main")
    $paras = $xml.SelectNodes("//w:p", $nsManager)
    $capture = $false
    foreach ($p in $paras) {
        $text = ""
        $p.SelectNodes(".//w:t", $nsManager) | ForEach-Object { $text += $_.InnerText }
        if ($text -match "2\. Giao diện admin") {
            $capture = $true
        }
        if ($text -match "3\. Giao diện nhân viên bếp") {
            $capture = $false
        }
        if ($capture) {
            Write-Output $text
        }
    }
}
Remove-Item -Recurse -Force $tempDir
