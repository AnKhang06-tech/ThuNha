$customerDir = "C:\Users\PC\BaiTapCuoiKy\app\src\main\java\com\example\baitapcuoiky\ui\customer"

Get-ChildItem -Path $customerDir -Filter "*.kt" | ForEach-Object {
    $content = Get-Content $_.FullName -Raw
    if ($content -notmatch "import com\.example\.baitapcuoiky\.R") {
        $newContent = $content -replace "package com\.example\.baitapcuoiky\.ui\.customer", "package com.example.baitapcuoiky.ui.customer`n`nimport com.example.baitapcuoiky.R"
        Set-Content -Path $_.FullName -Value $newContent
        Write-Host "Added R import to $_.Name"
    }
}
