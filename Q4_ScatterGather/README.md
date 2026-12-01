# Q4 – Scatter and Gather

- Root (rank 0) fills `sendBuf` with 16 integers (1..16).
- `MPI.COMM_WORLD.Scatter(...)` gives each of the 4 ranks 4 consecutive values (unit size = 4).
- Every rank doubles its 4 values locally.
- `MPI.COMM_WORLD.Gather(...)` collects the doubled chunks into `resultBuf` at the root.

Both calls use the same 9 parameters:
`sendbuf, sendoffset, sendcount, sendtype, recvbuf, recvoffset, recvcount, recvtype, root`.

Run (multicore):
```
javac -cp %MPJ_HOME%\lib\mpj.jar -d out Q4_ScatterGather\ScatterGather.java
cd out
mpjrun.bat -np 4 -dev multicore ScatterGather
```
Expected root output: `[2, 4, 6, 8, 10, 12, 14, 16, 18, 20, 22, 24, 26, 28, 30, 32]`
