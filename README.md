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
