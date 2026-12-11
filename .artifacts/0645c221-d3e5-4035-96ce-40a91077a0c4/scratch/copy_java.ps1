$source = "D:\java\com\example\nutrimeal"
$dest = "C:\Users\PC\BaiTapCuoiKy\app\src\main\java\com\example\nutrimeal"
if (!(Test-Path $dest)) {
    New-Item -ItemType Directory -Path $dest -Force
}
if (Test-Path $source) {
    Copy-Item -Path "$source\*" -Destination $dest -Recurse -Force
    Write-Host "Java/Kotlin files copied successfully!"
} else {
    Write-Host "Source java not found on D: drive."
}
