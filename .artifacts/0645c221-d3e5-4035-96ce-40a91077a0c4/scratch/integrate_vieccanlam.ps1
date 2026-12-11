$srcRes = "C:\Users\PC\BaiTapCuoiKy\ViecCanLam\res"
$destRes = "C:\Users\PC\BaiTapCuoiKy\app\src\main\res"
if (Test-Path $srcRes) {
    Copy-Item -Path "$srcRes\*" -Destination $destRes -Recurse -Force
    Write-Host "Res copied from ViecCanLam!"
}

$srcJava = "C:\Users\PC\BaiTapCuoiKy\ViecCanLam\java\com\example\nutrimeal"
$destJava = "C:\Users\PC\BaiTapCuoiKy\app\src\main\java\com\example\baitapcuoiky"
if (!(Test-Path $destJava)) {
    New-Item -ItemType Directory -Path $destJava -Force
}

if (Test-Path $srcJava) {
    Get-ChildItem -Path $srcJava -Filter "*.kt" | ForEach-Object {
        $destFile = Join-Path $destJava $_.Name
        $content = Get-Content $_.FullName -Raw
        $newContent = $content -replace "package com\.example\.nutrimeal", "package com.example.baitapcuoiky"
        $newContent = $newContent -replace "import com\.example\.nutrimeal", "import com.example.baitapcuoiky"
        Set-Content -Path $destFile -Value $newContent
    }
    Write-Host "Java/Kotlin files integrated and updated to baitapcuoiky!"
}
