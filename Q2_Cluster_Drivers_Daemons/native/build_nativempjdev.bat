@echo off
REM Command-line equivalent of the Visual Studio DLL project for nativempjdev.dll
REM Run from "x64 Native Tools Command Prompt for VS".
set MPI_SDK=C:\Program Files (x86)\Microsoft SDKs\MPI
set SRC=%MPJ_HOME%\src\mpjdev\natmpjdev\lib

cl /LD /O2 /Fe:nativempjdev.dll ^
   /I"%JAVA_HOME%\include" /I"%JAVA_HOME%\include\win32" /I"%MPI_SDK%\Include" ^
   "%SRC%\*.c" ^
   /link /LIBPATH:"%MPI_SDK%\Lib\x64" msmpi.lib

if exist nativempjdev.dll copy /Y nativempjdev.dll "%MPJ_HOME%\lib\"
