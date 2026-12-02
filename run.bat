@echo off
title Java Runner
color 0A

if not exist bin mkdir bin

echo Compiling...
javac -d bin src/main/*.java

if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b
)

echo Running...
cls
java -cp bin main.Main

echo.
echo Done!
pause
exit