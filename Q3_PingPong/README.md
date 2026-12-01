# Q3 – Ping-Pong with Point-to-Point Send/Recv

- `PingPong.java` – Rank 0 starts `counter = 0` and sends it with `MPI.COMM_WORLD.Send()`;
  Rank 1 receives with `MPI.COMM_WORLD.Recv()`, adds 1 and sends it back.
- The loop stops on both ranks when the counter reaches **10**; both then call `MPI.Finalize()`.
- Two tags are used (`PING_TAG = 100`, `PONG_TAG = 200`) so each direction is matched clearly.

Run (multicore):
```
javac -cp %MPJ_HOME%\lib\mpj.jar -d out Q3_PingPong\PingPong.java
cd out
mpjrun.bat -np 2 -dev multicore PingPong
```
In VS Code: **Terminal → Run Task… → Q3: Run PingPong (np=2, multicore)**.
