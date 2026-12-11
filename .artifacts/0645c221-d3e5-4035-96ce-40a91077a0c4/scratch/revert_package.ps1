$oldDir = "C:\Users\PC\BaiTapCuoiKy\app\src\main\java\com\example\nutrimeal"
$newDir = "C:\Users\PC\BaiTapCuoiKy\app\src\main\java\com\example\baitapcuoiky"

if (!(Test-Path $newDir)) {
    New-Item -ItemType Directory -Path $newDir -Force
}

if (Test-Path $oldDir) {
    Get-ChildItem -Path $oldDir -Recurse -Filter "*.kt" | ForEach-Object {
        $relPath = $_.FullName.Substring($oldDir.Length + 1)
        $destFile = Join-Path $newDir $relPath
        $destSubDir = [System.IO.Path]::GetDirectoryName($destFile)
        if (!(Test-Path $destSubDir)) {
            New-Item -ItemType Directory -Path $destSubDir -Force
        }

        $content = Get-Content $_.FullName -Raw
        $newContent = $content -replace "package com\.example\.nutrimeal", "package com.example.baitapcuoiky"
        $newContent = $newContent -replace "import com\.example\.nutrimeal", "import com.example.baitapcuoiky"
        Set-Content -Path $destFile -Value $newContent
    }
    Remove-Item -Recurse -Force $oldDir
    Write-Host "All Kotlin files moved and updated to baitapcuoiky!"
}
