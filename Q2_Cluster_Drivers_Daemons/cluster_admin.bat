@echo off
REM ------------------------------------------------------------------
REM  PDC Lab - Assignment 3, Question 2
REM  Helper for managing MPJ Express daemons on a Windows cluster.
REM  Usage: cluster_admin.bat [boot|status|clean|halt|run]
REM ------------------------------------------------------------------
if "%MPJ_HOME%"=="" set MPJ_HOME=C:\Users\shamm\Downloads\mpj-v0_44\mpj-v0_44
set PATH=%MPJ_HOME%\bin;%PATH%

if "%1"=="boot"   goto boot
if "%1"=="status" goto status
if "%1"=="clean"  goto clean
if "%1"=="halt"   goto halt
if "%1"=="run"    goto run
echo Usage: cluster_admin.bat [boot^|status^|clean^|halt^|run]
goto end

:boot
REM Start the daemon on this node (run on every node listed in machines)
call mpjdaemon.bat -boot
goto end

:status
REM Check daemon state on every node listed in the machines file
java -jar "%MPJ_HOME%\lib\daemonmanager.jar" -status -m machines
goto end

:clean
REM Kill leftover Java processes started by the daemons on all nodes
java -jar "%MPJ_HOME%\lib\daemonmanager.jar" -clean -m machines
goto end

:halt
REM Stop the daemon
call mpjdaemon.bat -halt
goto end

:run
REM Cluster run with niodev, 4 processes, JVM heap limits and a shared wdir
call mpjrun.bat -np 4 -dev niodev -machinesfile machines -wdir C:\mpjwork\ ^
     -Xms256m -Xmx1024m PingPong arg1 arg2
goto end

:end
