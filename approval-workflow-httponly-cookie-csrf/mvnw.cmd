@echo off
setlocal
rem Lightweight Windows Maven launcher for this project.
rem Downloads Apache Maven 3.9.11 automatically when it is not already cached.
set "MAVEN_VERSION=3.9.11"
set "MAVEN_DIST=%USERPROFILE%\.m2\wrapper\dists"
set "MAVEN_HOME=%MAVEN_DIST%\apache-maven-%MAVEN_VERSION%"
set "MAVEN_ZIP=%TEMP%\apache-maven-%MAVEN_VERSION%-bin.zip"
set "MAVEN_URL=https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/%MAVEN_VERSION%/apache-maven-%MAVEN_VERSION%-bin.zip"

if exist "%MAVEN_HOME%\bin\mvn.cmd" goto run_maven

echo Apache Maven %MAVEN_VERSION% was not found. Downloading it now...
if not exist "%MAVEN_DIST%" mkdir "%MAVEN_DIST%"
powershell -NoProfile -ExecutionPolicy Bypass -Command "$ErrorActionPreference='Stop'; Invoke-WebRequest -Uri '%MAVEN_URL%' -OutFile '%MAVEN_ZIP%'; Expand-Archive -LiteralPath '%MAVEN_ZIP%' -DestinationPath '%MAVEN_DIST%' -Force; Remove-Item -LiteralPath '%MAVEN_ZIP%' -Force"
if errorlevel 1 (
  echo ERROR: Could not download or extract Maven. Check your internet connection and try again.
  exit /b 1
)

:run_maven
call "%MAVEN_HOME%\bin\mvn.cmd" %*
exit /b %ERRORLEVEL%
