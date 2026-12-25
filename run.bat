@echo off
if not exist out mkdir out
javac -d out -sourcepath src src/Main.java
if errorlevel 1 (
    echo Compilation failed.
    exit /b 1
)
java -cp out Main
