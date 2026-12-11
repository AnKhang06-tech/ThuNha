$rootJava = "C:\Users\PC\BaiTapCuoiKy\app\src\main\java\com\example\baitapcuoiky"
$customerDir = Join-Path $rootJava "ui\customer"

if (!(Test-Path $customerDir)) {
    New-Item -ItemType Directory -Path $customerDir -Force
}

$filesToMove = @(
    "WelcomeActivity.kt",
    "LoginActivity.kt",
    "RegisterActivity.kt",
    "HomeActivity.kt",
    "ProfileSetupActivity.kt",
    "HomeFragment.kt",
    "FoodItem.kt",
    "OptionCards.kt",
    "PlaceholderFragment.kt"
)

foreach ($file in $filesToMove) {
    $srcFile = Join-Path $rootJava $file
    if (Test-Path $srcFile) {
        $destFile = Join-Path $customerDir $file
        $content = Get-Content $srcFile -Raw
        $newContent = $content -replace "package com\.example\.baitapcuoiky", "package com.example.baitapcuoiky.ui.customer"
        $newContent = $newContent -replace "import com\.example\.baitapcuoiky\.R", "import com.example.baitapcuoiky.R"
        $newContent = $newContent -replace "import com\.example\.baitapcuoiky\.HomeFragment", "import com.example.baitapcuoiky.ui.customer.HomeFragment"
        $newContent = $newContent -replace "import com\.example\.baitapcuoiky\.PlaceholderFragment", "import com.example.baitapcuoiky.ui.customer.PlaceholderFragment"
        $newContent = $newContent -replace "import com\.example\.baitapcuoiky\.FoodItem", "import com.example.baitapcuoiky.ui.customer.FoodItem"
        $newContent = $newContent -replace "import com\.example\.baitapcuoiky\.RegisterActivity", "import com.example.baitapcuoiky.ui.customer.RegisterActivity"
        $newContent = $newContent -replace "import com\.example\.baitapcuoiky\.ProfileSetupActivity", "import com.example.baitapcuoiky.ui.customer.ProfileSetupActivity"
        $newContent = $newContent -replace "import com\.example\.baitapcuoiky\.HomeActivity", "import com.example.baitapcuoiky.ui.customer.HomeActivity"
        Set-Content -Path $destFile -Value $newContent
        Remove-Item -Force $srcFile
        Write-Host "Moved and updated $file"
    }
}
