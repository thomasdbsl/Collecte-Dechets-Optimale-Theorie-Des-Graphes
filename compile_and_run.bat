@echo off
chcp 65001 > nul
cd /d "%~dp0"

if not exist out mkdir out

dir /s /b src\main\java\*.java > sources.txt
javac -encoding UTF-8 -d out @sources.txt

if errorlevel 1 (
    echo.
    echo Erreur de compilation.
    del sources.txt
    pause
    exit /b 1
)

del sources.txt
java -cp out Main
pause
