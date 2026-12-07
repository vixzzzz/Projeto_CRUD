$ErrorActionPreference = "Stop"

$projectDirectory = $PSScriptRoot
$jdkDirectory = $env:JAVA_HOME
if (-not $jdkDirectory) {
    $java = Get-Command java -ErrorAction SilentlyContinue
    if (-not $java) {
        throw "Instale um JDK 21 e configure JAVA_HOME antes de empacotar."
    }
    $startInfo = New-Object System.Diagnostics.ProcessStartInfo
    $startInfo.FileName = $java.Source
    $startInfo.Arguments = "-XshowSettings:properties -version"
    $startInfo.RedirectStandardError = $true
    $startInfo.RedirectStandardOutput = $true
    $startInfo.UseShellExecute = $false
    $javaProcess = New-Object System.Diagnostics.Process
    $javaProcess.StartInfo = $startInfo
    [void]$javaProcess.Start()
    $javaProperties = $javaProcess.StandardError.ReadToEnd() + $javaProcess.StandardOutput.ReadToEnd()
    $javaProcess.WaitForExit()
    $javaHomeLine = $javaProperties -split "`r?`n" |
        Select-String '^\s*java\.home\s*=' |
        Select-Object -First 1
    if (-not $javaHomeLine) {
        throw "Não foi possível localizar o JDK. Configure JAVA_HOME antes de empacotar."
    }
    $jdkDirectory = ($javaHomeLine.Line -split "=", 2)[1].Trim()
}

$jpackage = Join-Path $jdkDirectory "bin\jpackage.exe"
if (-not (Test-Path -LiteralPath $jpackage)) {
    throw "jpackage.exe não foi encontrado em '$jdkDirectory'. Configure JAVA_HOME para um JDK 21."
}

$maven = Get-Command mvn -ErrorAction SilentlyContinue
if (-not $maven) {
    throw "Maven não foi encontrado. Instale o Maven e execute este script novamente."
}

Push-Location $projectDirectory
try {
    $buildDirectory = Join-Path $env:TEMP "conexaosql-portable-build"
    & $maven.Source "-Dportable.build.directory=$buildDirectory" clean package
    if ($LASTEXITCODE -ne 0) {
        throw "O build Maven falhou."
    }

    $stagingDirectory = Join-Path $buildDirectory "portable-stage"
    if (Test-Path -LiteralPath $stagingDirectory) {
        Remove-Item -LiteralPath $stagingDirectory -Recurse -Force
    }
    New-Item -ItemType Directory -Path $stagingDirectory | Out-Null

    $inputDirectory = Join-Path $buildDirectory "portable-input"
    $mainJar = "conexaosql-1.0-SNAPSHOT.jar"
    Copy-Item -LiteralPath (Join-Path $buildDirectory $mainJar) -Destination $inputDirectory

    $arguments = @(
        "--type", "app-image",
        "--name", "conexaosql",
        "--input", $inputDirectory,
        "--main-jar", $mainJar,
        "--main-class", "com.conexaosql.main.Main",
        "--dest", $stagingDirectory,
        "--java-options", "-Dconexaosql.portable=true"
    )
    & $jpackage @arguments
    if ($LASTEXITCODE -ne 0) {
        throw "O empacotamento com jpackage falhou."
    }

    $releaseId = Get-Date -Format "yyyyMMdd-HHmmss-fff"
    $outputDirectory = Join-Path $projectDirectory "dist\conexaosql-portable-$releaseId"
    New-Item -ItemType Directory -Path $outputDirectory | Out-Null
    Copy-Item -Path (Join-Path $stagingDirectory "conexaosql\*") `
        -Destination $outputDirectory -Recurse -Force

    Write-Output "Aplicativo portátil criado em: $outputDirectory"
    Write-Output "Executável: $(Join-Path $outputDirectory 'conexaosql.exe')"
    Write-Output "Copie a pasta completa para o pendrive. O banco fica em dbhouse.sqlite, ao lado do executável."
}
finally {
    Pop-Location
}
