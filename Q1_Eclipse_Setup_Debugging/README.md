# Q1 – IDE Setup, Debugger Plugin and Multicore/Remote Debugging

## 1. System prerequisites
- Windows 10/11 (64-bit) with Administrator rights.
- Java Development Kit 8 or newer (this machine: Eclipse Adoptium JDK 17) – `java` and `javac` on PATH.
- Eclipse IDE for Java Developers.
- MPJ Express v0.44 extracted, e.g. `C:\Users\shamm\Downloads\mpj-v0_44\mpj-v0_44`.
- Environment variables: `MPJ_HOME` = install folder, and `%MPJ_HOME%\bin` added to `PATH`.
- The MPJ Express Debugger package (Eclipse plugin JAR) downloaded from the MPJ Express website.

## 2. Installing the debugger plugin
1. Unzip the MPJ Express Debugger package.
2. Copy the debugger `.jar` file into `<eclipse-install>\plugins`.
3. Close Eclipse, then right-click `eclipse.exe` → **Run as administrator** so the new plugin is registered.
4. Open **Run → Run Configurations…** and confirm **MPJ Express Application** appears in the left list.

## 3. Project and multicore run configuration
1. **File → New → Java Project** (e.g. `MPJEclipseTest`).
2. **Build Path → Configure Build Path → Libraries → Add External JARs** → `%MPJ_HOME%\lib\mpj.jar`.
3. Right-click **MPJ Express Application → New** and select the project and main class.
4. Set the MPJ_HOME/environment path, **number of processes** (e.g. 2) and **device = multicore**.
5. **Apply → Run**.

## 4. Local debugging
1. In the **MPJ Parameters** tab add parameter `debug` with value `8000`.
2. Double-click the left gutter to place breakpoints (see the `BREAKPOINT` line in `DebugDemo.java`).
3. Launch with **Debug** and switch to the **Debug Perspective**.
4. Each rank appears as a separate thread; select a thread and use **Step Into (F5)**,
   **Step Over (F6)** and **Step Return (F7)**; watch `rank`, `size`, `partial` in the Variables view.

## 5. Remote debugging: multicore vs cluster
| | Multicore mode | Cluster mode |
|---|---|---|
| Processes | Threads inside one JVM on one host | One JVM per rank on different nodes |
| Debug endpoint | One JDWP socket on `localhost:8000` | One socket per process on its own node |
| How Eclipse attaches | Remote Java Application → host + port | Hosts/ports come from the configuration (machines) file |

## 6. Working-directory / state partition errors in cluster runs
Each node starts its JVM in the daemon's own working directory, so ranks may not find the
same class files or see different file state. Fix: give every node the same absolute folder
(or a shared network drive), pass it with `-wdir`, copy the compiled classes there,
run `mpjclean`/`mpjhalt` then `mpjboot` to restart daemons with a clean state.
