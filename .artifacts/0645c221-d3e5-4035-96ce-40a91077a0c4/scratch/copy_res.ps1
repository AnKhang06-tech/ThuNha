$source = "D:\res"
$dest = "C:\Users\PC\BaiTapCuoiKy\app\src\main\res"
if (Test-Path $source) {
    Copy-Item -Path "$source\*" -Destination $dest -Recurse -Force
    Write-Host "Resources copied successfully!"
} else {
    Write-Host "Source res not found on D: drive."
}
