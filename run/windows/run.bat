@echo off
cd /d "%~dp0..\.."
if not exist bin mkdir bin
javac -d bin src\idsys\Id.java src\App.java
if %errorlevel% neq 0 exit /b %errorlevel%
java -cp bin App
pause