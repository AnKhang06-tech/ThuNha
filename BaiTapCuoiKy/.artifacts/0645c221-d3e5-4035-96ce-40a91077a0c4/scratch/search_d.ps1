$drives = [System.IO.DriveInfo]::GetDrives()
foreach ($d in $drives) {
    if ($d.Name -like "D:*" -and $d.IsReady) {
        Write-Host "Scanning D: drive..."
        $foundRes = Get-ChildItem -Path "D:\" -Filter "res" -Recurse -ErrorAction SilentlyContinue -Depth 3
        $foundJava = Get-ChildItem -Path "D:\" -Filter "java" -Recurse -ErrorAction SilentlyContinue -Depth 3
        $foundReadme = Get-ChildItem -Path "D:\" -Filter "readme.txt" -Recurse -ErrorAction SilentlyContinue -Depth 4

        if ($foundRes) { Write-Host "Found res:"; foreach($f in $foundRes) { $f.FullName } }
        if ($foundJava) { Write-Host "Found java:"; foreach($f in $foundJava) { $f.FullName } }
        if ($foundReadme) { Write-Host "Found readme.txt:"; foreach($f in $foundReadme) { $f.FullName } }
    }
}
