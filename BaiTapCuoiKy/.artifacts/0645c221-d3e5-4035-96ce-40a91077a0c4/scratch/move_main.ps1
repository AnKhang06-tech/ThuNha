$mainFile = "C:\Users\PC\BaiTapCuoiKy\app\src\main\java\com\example\baitapcuoiky\MainActivity.kt"
$destDir = "C:\Users\PC\BaiTapCuoiKy\app\src\main\java\com\example\nutrimeal"

if (Test-Path $mainFile) {
    $content = Get-Content $mainFile -Raw
    $newContent = $content -replace "package com\.example\.baitapcuoiky", "package com.example.nutrimeal"
    $newContent = $newContent -replace "import com\.example\.baitapcuoiky\.ui\.admin\.", "import com.example.nutrimeal.ui.admin."
    $newContent = $newContent -replace "import com\.example\.baitapcuoiky\.databinding\.", "import com.example.nutrimeal.databinding."
    $destFile = Join-Path $destDir "MainActivity.kt"
    Set-Content -Path $destFile -Value $newContent
    Remove-Item -Force $mainFile
    Write-Host "MainActivity moved and updated!"
}

# Remove old com.example.baitapcuoiky directory if empty
$oldRoot = "C:\Users\PC\BaiTapCuoiKy\app\src\main\java\com\example\baitapcuoiky"
if (Test-Path $oldRoot) {
    Remove-Item -Recurse -Force $oldRoot -ErrorAction SilentlyContinue
}
