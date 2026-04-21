@echo off
title Java Runner
color 0A

echo Compiling...
javac -d bin src/main/*.java

if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b
)

echo Running...
cd bin
cls
java main.Main

cls
echo.
echo Done!
pause
exit
