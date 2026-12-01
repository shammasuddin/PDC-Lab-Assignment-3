# PDC Lab – Assignment 3 (CS-426L, Fall 2026)

**Student:** Shammas Ud Din – 247154 – BSCYS-F24-B
**Instructor:** Mr. Qaiser Ali – Air University, Kharian Campus

Parallel Java programs written with **MPJ Express v0.44** (mpiJava 1.2 API) and run in the
multicore configuration from **VS Code** on Windows (JDK 17).

| Folder | Question | Contents |
|---|---|---|
| `Q1_Eclipse_Setup_Debugging` | Q1 | IDE/debugger setup notes, `DebugDemo.java` for breakpoint practice |
| `Q2_Cluster_Drivers_Daemons` | Q2 | Device comparison, native DLL build steps, `machines`, daemon scripts, `JvmArgsDemo.java` |
| `Q3_PingPong` | Q3 | `PingPong.java` – Send/Recv ping-pong until counter = 10 |
| `Q4_ScatterGather` | Q4 | `ScatterGather.java` – Scatter 16 ints to 4 ranks, double, Gather |
| `screenshots` | All | Evidence screenshots used in the report |

## Setup
1. Extract MPJ Express to `C:\Users\shamm\Downloads\mpj-v0_44\mpj-v0_44` (this is `MPJ_HOME`).
2. Open this folder in VS Code – `.vscode/tasks.json` sets `MPJ_HOME`, `JAVA_HOME` and `PATH`.
3. **Terminal → Run Task…** and pick a task, e.g. `Q3: Run PingPong (np=2, multicore)`.

## Manual commands
```
javac -cp %MPJ_HOME%\lib\mpj.jar -d out Q3_PingPong\PingPong.java
cd out
mpjrun.bat -np 2 PingPong
```

## One-click run scripts (Windows)
| Script | What it runs |
|---|---|
| `run_q1_debugdemo.bat` | Q1 `DebugDemo` with `-np 2 -dev multicore` |
| `run_q2_jvmargs.bat` | Q2 `JvmArgsDemo` with `-Xms256M -Xmx512M` and args `alpha beta gamma` |
| `run_q3_pingpong.bat` | Q3 `PingPong` with `-np 2 -dev multicore` |
| `run_q4_scattergather.bat` | Q4 `ScatterGather` with `-np 4 -dev multicore` |

Each script sets `MPJ_HOME`, `JAVA_HOME` and `PATH`, compiles into `out\` with `mpj.jar`
and starts the program through `mpjrun.bat`.

## Screenshots
| # | Screenshot | Shows |
|---|---|---|
| 1 | [MPJ_HOME folder](screenshots/01_mpj_home_folder.png) | Extracted MPJ Express v0.44 (`bin`, `lib`, `conf`, `debugger`, `src`) |
| 2 | [mpj.jar](screenshots/02_mpj_lib_mpj_jar.png) | `lib\mpj.jar` used on the compile classpath |
| 3 | [Debugger plugin](screenshots/03_q1_debugger_plugin.png) | MPJ Express Debugger Eclipse plugin project (`plugin.xml`) |
| 4 | [DebugDemo code](screenshots/04_q1_debugdemo_code.png) | Breakpoint line used for the debugging workflow |
| 5 | [DebugDemo output](screenshots/05_q1_debugdemo_output.png) | Two ranks print their partial sums (2500 + 2550 = 5050) |
| 6 | [Native JNI sources](screenshots/06_q2_native_jni_sources.png) | `.c`/`.h` files compiled into `nativempjdev.dll` |
| 7 | [machines file](screenshots/07_q2_machines_file.png) | One host name / IP per line |
| 8 | [Daemon script](screenshots/08_q2_cluster_admin_script.png) | boot / status / clean / halt commands |
| 9 | [JvmArgsDemo code](screenshots/09_q2_jvmargs_code.png) | `MPI.Init(args)` returns the application arguments |
| 10 | [JvmArgsDemo output](screenshots/10_q2_jvmargs_output.png) | 512 MB heap and `alpha beta gamma` received by each rank |
| 11 | [Log levels](screenshots/11_q2_log_levels_conf.png) | `mpjexpress.conf` log level keys |
| 12 | [PingPong code](screenshots/12_q3_pingpong_code.png) | Send/Recv loop on rank 0 |
| 13 | [PingPong output (start)](screenshots/13_q3_pingpong_output_start.png) | Compile + `mpjrun.bat -np 2` start-up |
| 14 | [PingPong output (end)](screenshots/14_q3_pingpong_output_end.png) | Counter reaches 10, both ranks finalize |
| 15 | [ScatterGather code](screenshots/15_q4_scattergather_code.png) | `Scatter()`, local doubling, `Gather()` |
| 16 | [ScatterGather output](screenshots/16_q4_scattergather_output.png) | 16 values scattered to 4 ranks and gathered doubled |
