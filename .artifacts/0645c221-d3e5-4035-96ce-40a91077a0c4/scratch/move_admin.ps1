$srcDir = "C:\Users\PC\BaiTapCuoiKy\app\src\main\java\com\example\baitapcuoiky\ui\admin"
$destDir = "C:\Users\PC\BaiTapCuoiKy\app\src\main\java\com\example\nutrimeal\ui\admin"

if (!(Test-Path $destDir)) {
    New-Item -ItemType Directory -Path $destDir -Force
}

if (Test-Path $srcDir) {
    Get-ChildItem -Path $srcDir -Filter "*.kt" | ForEach-Object {
        $destFile = Join-Path $destDir $_.Name
        $content = Get-Content $_.FullName -Raw
        $newContent = $content -replace "package com\.example\.baitapcuoiky\.ui\.admin", "package com.example.nutrimeal.ui.admin"
        $newContent = $newContent -replace "import com\.example\.baitapcuoiky\.R", "import com.example.nutrimeal.R"
        $newContent = $newContent -replace "import com\.example\.baitapcuoiky\.MainActivity", "import com.example.nutrimeal.MainActivity"
        $newContent = $newContent -replace "import com\.example\.baitapcuoiky\.databinding\.", "import com.example.nutrimeal.databinding."
        $newContent = $newContent -replace "import com\.example\.baitapcuoiky\.ui\.admin\.", "import com.example.nutrimeal.ui.admin."
        Set-Content -Path $destFile -Value $newContent
    }
    Remove-Item -Recurse -Force $srcDir
    Write-Host "Admin files moved and updated successfully!"
}
