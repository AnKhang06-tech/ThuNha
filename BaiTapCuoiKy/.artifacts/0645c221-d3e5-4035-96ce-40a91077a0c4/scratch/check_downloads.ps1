$downloadPath = "C:\Users\PC\Downloads"
if (Test-Path $downloadPath) {
    Get-ChildItem -Path $downloadPath -Recurse -Depth 2 -ErrorAction SilentlyContinue | Where-Object { $_.Name -match "res|layout|readme|phan|Phan" } | Select-Object FullName
}
