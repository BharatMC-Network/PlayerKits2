$json = Get-Content -Raw "C:\Users\Ayush\Music\Mods\antigravpl\BharatRTP\old_location_util.json" | ConvertFrom-Json
$content = $json.CodeContent -replace '\\n', "`r`n" -replace '\\t', "    " -replace '\\"', '"'
[System.IO.File]::WriteAllText("C:\Users\Ayush\Music\Mods\antigravpl\BharatRTP\old_location_util_content.java", $content)
