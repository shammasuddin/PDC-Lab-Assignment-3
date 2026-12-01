# Building the JNI wrapper `nativempjdev.dll` (Visual Studio + MS-MPI)

Prerequisites: Visual Studio (Desktop development with C++), MS-MPI runtime + SDK, JDK, MPJ Express.

1. **File → New → Project → Win32 Project / Empty Project**, name it `nativempjdev`.
2. Application type **DLL**, tick **Empty project** (Configuration Type = *Dynamic Library (.dll)*), platform **x64**.
3. **Project → Properties → C/C++ → General → Additional Include Directories**
   - `%JAVA_HOME%\include`
   - `%JAVA_HOME%\include\win32`
   - `C:\Program Files (x86)\Microsoft SDKs\MPI\Include`
4. **Linker → General → Additional Library Directories**: `C:\Program Files (x86)\Microsoft SDKs\MPI\Lib\x64`
5. **Linker → Input → Additional Dependencies**: add `msmpi.lib`.
6. **Header Files → Add → Existing Item…** → all `*.h` from `%MPJ_HOME%\src\mpjdev\natmpjdev\lib`.
7. **Source Files → Add → Existing Item…** → all `*.c` from the same folder.
8. **Build → Build Solution** (Release | x64) → produces `x64\Release\nativempjdev.dll`.
9. Copy `nativempjdev.dll` into `%MPJ_HOME%\lib`.
10. Run: `mpjrun.bat -np 2 -dev native HelloWorld` (uses `mpiexec` underneath).

Command-line equivalent (Developer Command Prompt), see `build_nativempjdev.bat`.
