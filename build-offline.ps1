# ---------------------------------------------------------------------------
# 离线授权构建脚本 (remix-mcp918)
#
# 用 JDK8 javac 全量编译源码，叠加资源目录，产出已移除在线鉴权门的客户端 jar。
# 之所以不用 gradle 打包：本机 gradle 不在 PATH，且 gradle 打包会因 Windows 保留
# 文件名 (xyz/vladymyr/velix/subscriber/subscription/aux.class) 而丢类。
#
# 用法：
#   pwsh -File build-offline.ps1
#   pwsh -File build-offline.ps1 -JdkHome 'D:\jdk8' -OutJar 'build\libs\custom.jar'
#
# JDK 8 查找顺序：-JdkHome 参数 > 环境变量 JAVA8_HOME > %USERPROFILE%\.jdks 下的
# temurin/zulu 1.8 > JAVA_HOME > %USERPROFILE%\.jdks 里任意含 javac 的 1.8 目录。
# ---------------------------------------------------------------------------
param(
    [string]$JdkHome = '',
    [string]$OutJar  = 'build\libs\remix-mcp918-1.0.0-offline.jar'
)

$ErrorActionPreference = 'Stop'
$root = Split-Path -Parent $MyInvocation.MyCommand.Path
Push-Location $root
try {
    function Resolve-Jdk8([string]$Explicit) {
        $candidates = @()
        if ($Explicit) { $candidates += $Explicit }
        if ($env:JAVA8_HOME) { $candidates += $env:JAVA8_HOME }
        $candidates += (Join-Path $env:USERPROFILE '.jdks\temurin-1.8.0_482')
        $candidates += (Join-Path $env:USERPROFILE '.jdks\zulu8.92.0.21-ca-fx-jre8.0.482-win_x64')
        if ($env:JAVA_HOME) { $candidates += $env:JAVA_HOME }
        foreach ($c in $candidates) {
            if (-not $c) { continue }
            if ((Test-Path (Join-Path $c 'bin\javac.exe')) -or (Test-Path (Join-Path $c 'bin\javac'))) { return $c }
        }
        $jdks = Join-Path $env:USERPROFILE '.jdks'
        if (Test-Path $jdks) {
            foreach ($d in (Get-ChildItem $jdks -Directory -ErrorAction SilentlyContinue)) {
                if ($d.Name -notmatch '1\.8|jdk8|jre8') { continue }
                if (Test-Path (Join-Path $d.FullName 'bin\javac.exe')) { return $d.FullName }
            }
        }
        throw '找不到 JDK 8。请用 -JdkHome <JDK8 路径> 指定，或设置环境变量 JAVA8_HOME。'
    }

    $JdkHome = Resolve-Jdk8 $JdkHome
    $javac = Join-Path $JdkHome 'bin\javac.exe'
    $jarTool = Join-Path $JdkHome 'bin\jar.exe'
    if (-not (Test-Path $javac)) { throw "javac not found: $javac" }
    Write-Host "JDK8: $JdkHome"

    $classes = Join-Path $root 'build\classes-offline'
    $dist    = Join-Path $root 'build\dist-offline'
    $work    = Join-Path $root 'build\offline-work'
    New-Item -ItemType Directory -Force -Path $classes, $work | Out-Null
    if (Test-Path $dist) { Remove-Item -Recurse -Force $dist }

    # 1. 编译参数：源文件清单 + classpath
    $sources = Get-ChildItem -Recurse -File -Filter *.java (Join-Path $root 'src\main\java') |
        ForEach-Object { '"' + ($_.FullName -replace '\\', '/') + '"' }
    $argfile = Join-Path $work 'sources.txt'
    [IO.File]::WriteAllLines($argfile, $sources, (New-Object Text.UTF8Encoding($false)))

    $classpath = ((Get-ChildItem (Join-Path $root 'libs') -Filter *.jar |
        ForEach-Object { $_.FullName }) -join ';')

    Write-Host "[1/4] compiling $($sources.Count) sources ..."
    & $javac '-J-Xmx3g' '-encoding' 'UTF-8' '-nowarn' '-XDignore.symbol.file' `
        '-Xmaxerrs' '500' '-source' '1.8' '-target' '1.8' `
        '-cp' $classpath '-d' $classes "@$argfile"
    if ($LASTEXITCODE -ne 0) { throw "javac failed with exit code $LASTEXITCODE" }

    # 2. 组装 dist：class + 资源
    Write-Host '[2/4] assembling distribution ...'
    New-Item -ItemType Directory -Force -Path $dist | Out-Null
    # aux.class 会被 Copy-Item 拒绝（Windows 保留设备名），这里跳过，稍后单独补
    Copy-Item -Recurse -Force (Join-Path $classes '*') $dist -ErrorAction SilentlyContinue
    # 资源优先取 gradle 处理过的 build\resources\main，缺失时直接用 src\main\resources
    $resSrc = Join-Path $root 'build\resources\main'
    if (-not (Test-Path $resSrc)) { $resSrc = Join-Path $root 'src\main\resources' }
    Copy-Item -Recurse -Force (Join-Path $resSrc '*') $dist -ErrorAction SilentlyContinue

    # aux.class 是 Windows 保留设备名，Copy-Item 会跳过，用 \\?\ 前缀补上
    $auxName = 'xyz\vladymyr\velix\subscriber\subscription\aux.class'
    $auxSrc = '\\?\' + (Join-Path $classes $auxName)
    $auxDst = Join-Path $dist $auxName
    if ((Test-Path -LiteralPath $auxSrc) -and -not (Test-Path -LiteralPath $auxDst)) {
        [IO.File]::Copy($auxSrc, $auxDst, $true)
        Write-Host '      restored aux.class via extended-length path'
    }

    # 3. 打包
    Write-Host '[3/4] packaging ...'
    $manifest = Join-Path $work 'MANIFEST.MF'
    [IO.File]::WriteAllText($manifest,
        "Manifest-Version: 1.0`r`nMain-Class: net.minecraft.client.main.Main`r`n`r`n",
        (New-Object Text.UTF8Encoding($false)))
    $outPath = Join-Path $root $OutJar
    New-Item -ItemType Directory -Force -Path (Split-Path -Parent $outPath) | Out-Null
    if (Test-Path $outPath) { Remove-Item -Force $outPath }
    & $jarTool cfm $outPath $manifest -C $dist .
    if ($LASTEXITCODE -ne 0) { throw "jar failed with exit code $LASTEXITCODE" }

    # 4. 校验
    Write-Host '[4/4] verifying ...'
    $entries = & $jarTool tf $outPath
    $hasAux = [bool]($entries | Where-Object { $_ -eq 'xyz/vladymyr/velix/subscriber/subscription/aux.class' })
    $hasGrant = [bool]($entries | Where-Object { $_ -eq 'xyz/vladymyr/velix/auth/OfflineGrantFactory.class' })
    $hasAssets = [bool]($entries | Where-Object { $_ -eq 'assets/minecraft/lang/en_US.lang' })
    Write-Host ("      entries={0} aux.class={1} OfflineGrantFactory={2} assets={3}" -f $entries.Count, $hasAux, $hasGrant, $hasAssets)
    if (-not $hasAux) { throw 'aux.class missing from jar' }
    if (-not $hasGrant) { throw 'OfflineGrantFactory.class missing from jar' }
    Get-Item $outPath | Select-Object Name, Length, LastWriteTime | Format-Table -AutoSize
} finally {
    Pop-Location
}
