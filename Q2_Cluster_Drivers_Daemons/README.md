# Q2 – Cluster Execution, Device Drivers, Native Compilation and Daemons

## 1. Communication devices
| Device | How it works | Best for |
|---|---|---|
| `niodev` | Pure Java, uses Java NIO sockets over Ethernet/TCP. One JVM per rank, started by the daemon on each node. | Clusters / networks of PCs, portable |
| `hybdev` | Hybrid: inside a node ranks are threads using the shared-memory (multicore/smpdev) device, between nodes it uses `niodev`. | Clusters of multicore machines |
| `native` | JNI wrapper (`nativempjdev.dll`) forwards MPJ calls to a native MPI (MS-MPI, MPICH, Open MPI). Launched through `mpiexec`. | Fast interconnects, tuned native collectives |

## 2. Building `nativempjdev.dll` in Visual Studio
See [`native/BUILD_NATIVE.md`](native/BUILD_NATIVE.md).

## 3. Machines file
Plain text file named `machines`, one host name / IP per line (see [`machines`](machines)).
Do not put comments in it: MPJ reads every non-empty line as a host name.
Ranks are placed on the hosts in the order they are listed.

## 4. Daemon administration
| Task | Windows | Linux |
|---|---|---|
| Boot | `mpjdaemon.bat -boot` (on every node, as Administrator) | `mpjboot machines` |
| Status | `mpjdaemon.bat -status` | `mpjstatus machines` |
| Clean | `java -jar %MPJ_HOME%\lib\daemonmanager.jar -clean -m machines` | `mpjclean machines` |
| Halt | `mpjdaemon.bat -halt` | `mpjhalt machines` |

Helper scripts: [`cluster_admin.bat`](cluster_admin.bat), [`cluster_admin.sh`](cluster_admin.sh).

## 5. JVM options, application arguments and logging
- JVM options go **before** the class name: `mpjrun.bat -np 2 -Xms256M -Xmx512M JvmArgsDemo alpha beta gamma`
- Application arguments go **after** the class name and are returned by `String[] appArgs = MPI.Init(args);`
  (demo: [`JvmArgsDemo.java`](JvmArgsDemo.java)).
- Logging is switched on in `%MPJ_HOME%\conf\mpjexpress.conf` by changing `OFF` to `DEBUG`:
  - `mpjexpress.mpjrun.loglevel` → `mpjrun.log` in the current directory
  - `mpjexpress.mpi.loglevel` → `%MPJ_HOME%\logs\<user>-mpj-<rank>.log`
  - `mpjexpress.mpjdaemon.loglevel` → `%MPJ_HOME%\logs\daemon-<machine>.log`
