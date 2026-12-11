Add-Type -AssemblyName System.IO.Compression.FileSystem
$path = "C:\Users\PC\Downloads\BaoCao2_LTTD.docx"
$tempDir = "C:\Users\PC\Downloads\temp_docx_inspect"
if (Test-Path $tempDir) { Remove-Item -Recurse -Force $tempDir }
[System.IO.Compression.ZipFile]::ExtractToDirectory($path, $tempDir)

$relsPath = Join-Path $tempDir "word\_rels\document.xml.rels"
$xmlPath = Join-Path $tempDir "word\document.xml"

if (Test-Path $xmlPath) {
    [xml]$xml = Get-Content $xmlPath -Raw
    $nsManager = New-Object System.Xml.XmlNamespaceManager($xml.NameTable)
    $nsManager.AddNamespace("w", "http://schemas.openxmlformats.org/wordprocessingml/2006/main")
    $nsManager.AddNamespace("a", "http://schemas.openxmlformats.org/drawingml/2006/main")
    $nsManager.AddNamespace("pic", "http://schemas.openxmlformats.org/drawingml/2006/picture")
    $nsManager.AddNamespace("r", "http://schemas.openxmlformats.org/officeDocument/2006/relationships")

    # Read rels
    [xml]$rels = Get-Content $relsPath -Raw
    $relMap = @{}
    foreach ($rel in $rels.Relationships.Relationship) {
        $relMap[$rel.Id] = $rel.Target
    }

    # Find paragraphs and images
    $paras = $xml.SelectNodes("//w:p", $nsManager)
    foreach ($p in $paras) {
        $text = ""
        $p.SelectNodes(".//w:t", $nsManager) | ForEach-Object { $text += $_.InnerText }

        # Check for images in this paragraph
        $blips = $p.SelectNodes(".//a:blip", $nsManager)
        $imgInfo = @()
        foreach ($blip in $blips) {
            $embedId = $blip.GetAttribute("embed", "http://schemas.openxmlformats.org/officeDocument/2006/relationships")
            if ($embedId -and $relMap[$embedId]) {
                $imgInfo += $relMap[$embedId]
            }
        }

        if ($text.Trim() -ne "" -or $imgInfo.Count -gt 0) {
            Write-Host "Text: $text"
            if ($imgInfo.Count -gt 0) {
                Write-Host "  Images: $($imgInfo -join ', ')"
            }
        }
    }
}
Remove-Item -Recurse -Force $tempDir
