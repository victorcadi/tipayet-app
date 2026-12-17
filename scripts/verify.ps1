$ErrorActionPreference = 'Stop'
if (Test-Path 'C:\Users\Formation\.jdks\graalvm-jdk-25\bin\java.exe') {
    $env:JAVA_HOME = 'C:\Users\Formation\.jdks\graalvm-jdk-25'
    $env:Path = "$env:JAVA_HOME\bin;$env:Path"
}
$env:SPRING_PROFILES_ACTIVE = 'dev'
& (Join-Path $PSScriptRoot '..\mvnw.cmd') clean test
if ($LASTEXITCODE -ne 0) {
    Write-Error "TiPayet verification failed (exit code $LASTEXITCODE)."
    exit $LASTEXITCODE
}
Write-Host 'TiPayet verification succeeded.'
