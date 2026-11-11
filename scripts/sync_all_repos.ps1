<#
.SYNOPSIS
    Syncs and pushes git changes across all connected repositories in the BharatMC Ecosystem.
.DESCRIPTION
    Scans designated repositories:
    - Root Network (D:\BharatMC\BharatMC V5.0) -> github.com/brdshado/BharatMC
    - Web / Backend / Bot (D:\BharatMC\BharatMC V5.0\bmc) -> github.com/brdshado/bmc
    - Network Docs (D:\BharatMC\BharatMC V5.0\bharatmc-docs) -> github.com/BharatMC-Network/docs
    - All In-House Paper Plugins (D:\BharatMC\BharatMC V5.0\Plugins\inhouse\paper\*)
    - BMC Plugins Suite (D:\BharatMC\Github\BMC-Plugins) -> github.com/BharatMC-Network/bmc-plugins
#>

param(
    [string]$CommitMessage = ""
)

$TargetRepos = @(
    "D:\BharatMC\BharatMC V5.0",
    "D:\BharatMC\BharatMC V5.0\bmc",
    "D:\BharatMC\BharatMC V5.0\bharatmc-docs",
    "D:\BharatMC\Github\BMC-Plugins"
)

# Add all paper plugins dynamically
$paperPlugins = Get-ChildItem -Path "D:\BharatMC\BharatMC V5.0\Plugins\inhouse\paper" -Directory
foreach ($p in $paperPlugins) {
    if (Test-Path "$($p.FullName)\.git") {
        $TargetRepos += $p.FullName
    }
}

# Add any velocity plugins if git initialized
$velocityPlugins = Get-ChildItem -Path "D:\BharatMC\BharatMC V5.0\Plugins\inhouse\velocity" -Directory -ErrorAction SilentlyContinue
foreach ($vp in $velocityPlugins) {
    if (Test-Path "$($vp.FullName)\.git") {
        $TargetRepos += $vp.FullName
    }
}

Write-Host "==================================================" -ForegroundColor Cyan
Write-Host " [BharatMC Network] Ecosystem Multi-Repo Sync " -ForegroundColor Cyan
Write-Host "==================================================" -ForegroundColor Cyan

foreach ($repo in $TargetRepos) {
    if (-not (Test-Path "$repo\.git")) {
        continue
    }

    $repoName = Split-Path $repo -Leaf
    Write-Host "`nScanning repository: [$repoName] ($repo)" -ForegroundColor Yellow
    
    $status = git -C $repo status --porcelain 2>$null
    $unpushed = git -C $repo cherry -v 2>$null

    $hasChanges = [bool]$status
    $hasUnpushed = [bool]$unpushed

    if (-not $hasChanges -and -not $hasUnpushed) {
        Write-Host "  [OK] Clean and up-to-date with remote." -ForegroundColor Green
        continue
    }

    $currentBranch = (git -C $repo rev-parse --abbrev-ref HEAD 2>$null).Trim()
    if (-not $currentBranch) {
        $currentBranch = "main"
    }

    if ($hasChanges) {
        Write-Host "  [+] Staging modified changes in $repoName..." -ForegroundColor Magenta
        
        # Git add tracked and modified items
        git -C $repo add -A

        $msg = $CommitMessage
        if (-not $msg) {
            $timestamp = Get-Date -Format "yyyy-MM-dd HH:mm:ss"
            $msg = "chore($repoName): automated sync updates on $timestamp"
        }

        git -C $repo commit -m "$msg"
        Write-Host "  [+] Committed with message: '$msg'" -ForegroundColor Cyan
    }

    # Mandate: Always pull remote changes with rebase first before pushing
    Write-Host "  [↓] Pulling latest changes from origin/$currentBranch before push..." -ForegroundColor Yellow
    $pullOut = git -C $repo pull --rebase origin $currentBranch 2>&1
    if ($LASTEXITCODE -ne 0) {
        Write-Host "  [!] Notice during pull --rebase on $($repoName): $pullOut" -ForegroundColor DarkYellow
    }

    Write-Host "  [Pushing] Pushing branch '$currentBranch' to remote..." -ForegroundColor Cyan
    $pushOut = git -C $repo push origin $currentBranch 2>&1
    if ($LASTEXITCODE -eq 0) {
        Write-Host "  [SUCCESS] Pushed successfully to $repoName ($currentBranch)!" -ForegroundColor Green
    } else {
        Write-Host "  [NOTICE] Remote push needs rebase. Retrying git pull --rebase..." -ForegroundColor Yellow
        git -C $repo pull --rebase origin $currentBranch 2>&1
        $pushOutRetry = git -C $repo push origin $currentBranch 2>&1
        if ($LASTEXITCODE -eq 0) {
            Write-Host "  [SUCCESS] Rebase & Pushed successfully to $repoName!" -ForegroundColor Green
        } else {
            Write-Host "  [WARNING] Push issue in $($repoName):`n$pushOutRetry" -ForegroundColor Red
        }
    }
}

Write-Host "`n==================================================" -ForegroundColor Cyan
Write-Host " All BharatMC-Network Repositories Synchronized! " -ForegroundColor Green
Write-Host "==================================================" -ForegroundColor Cyan
