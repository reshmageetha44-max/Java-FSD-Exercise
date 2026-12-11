@echo off
setlocal
if exist out rmdir /s /q out
mkdir out
for /r src %%f in (*.java) do @echo %%f>>sources.txt
javac --release 17 -encoding UTF-8 -d out @sources.txt
if errorlevel 1 exit /b 1
java -cp out com.ridehailing.app.ChennaiRideApp > output.txt
type output.txt
del sources.txt
