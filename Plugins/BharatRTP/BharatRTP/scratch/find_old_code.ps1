$logPath = "C:\Users\Ayush\.gemini\antigravity\brain\b673e218-6380-4fde-b7d5-fcb57009f4b1\.system_generated\logs\transcript.jsonl"
$outPath = "C:\Users\Ayush\Music\Mods\antigravpl\BharatRTP\old_location_util.json"

$lines = Get-Content $logPath
foreach ($line in $lines) {
    if ([string]::IsNullOrWhiteSpace($line)) { continue }
    try {
        $data = ConvertFrom-Json $line -ErrorAction SilentlyContinue
        if ($data -and $data.tool_calls) {
            foreach ($tc in $data.tool_calls) {
                if ($tc.name -eq "default_api:write_to_file" -or $tc.name -eq "write_to_file") {
                    $args = $tc.args
                    if ($args -and $args.TargetFile -and $args.TargetFile.Contains("LocationUtil.java")) {
                        $args | ConvertTo-Json -Depth 5 | Out-File -FilePath $outPath -Encoding utf8
                        Write-Host "Found and extracted!"
                        exit
                    }
                }
            }
        }
    } catch {
        # ignore errors
    }
}
Write-Host "Not found"
