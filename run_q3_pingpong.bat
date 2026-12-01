@echo off
REM PDC Lab - Assignment 3: Q3 - PingPong (np=2, multicore)
REM Compiles with mpj.jar and runs with MPJ Express mpjrun.bat (multicore).
title Q3 - PingPong (np=2, multicore)
set MPJ_HOME=C:\Users\shamm\Downloads\mpj-v0_44\mpj-v0_44
set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-17.0.21.10002-hotspot
set PATH=%JAVA_HOME%\bin;%MPJ_HOME%\bin;%PATH%
cd /d "%~dp0"

echo ==================================================================
echo  Q3 - PingPong (np=2, multicore)
echo  MPJ_HOME = %MPJ_HOME%
echo ==================================================================
echo ^> javac -cp %%MPJ_HOME%%\lib\mpj.jar -d out
echo          Q3_PingPong\PingPong.java
javac -cp "%MPJ_HOME%\lib\mpj.jar" -d out Q3_PingPong\PingPong.java
if errorlevel 1 goto fail

echo ^> cd out ^& mpjrun.bat -np 2 -dev multicore PingPong 
cd out
call mpjrun.bat -np 2 -dev multicore PingPong 
cd ..
echo.
echo ------------------------------ done ------------------------------
pause
exit /b 0

:fail
echo Compilation failed.
pause
exit /b 1
