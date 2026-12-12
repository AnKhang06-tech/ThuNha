Write-Host "--- README.txt ---"
if (Test-Path "D:\README.txt") {
    Get-Content "D:\README.txt"
}

Write-Host "--- D:\res files ---"
if (Test-Path "D:\res") {
    Get-ChildItem -Path "D:\res" -Recurse | Select-Object FullName
}

Write-Host "--- D:\java files ---"
if (Test-Path "D:\java") {
    Get-ChildItem -Path "D:\java" -Recurse | Select-Object FullName
}
