@rem Gradle wrapper script for Windows
@if "%DEBUG%"=="" @echo off
setlocal

set JAVA_HOME=C:\Users\f0LZY\AppData\Roaming\PrismLauncher\java\java-runtime-gamma
set GRADLE_HOME=C:\Users\f0LZY\.gradle\wrapper\dists\gradle-8.2-bin\bbg7u40eoinfdyxsxr3z4i7ta\gradle-8.2
set DIRNAME=%~dp0
if "%DIRNAME%"=="" set DIRNAME=.

"%GRADLE_HOME%\bin\gradle.bat" %*

endlocal