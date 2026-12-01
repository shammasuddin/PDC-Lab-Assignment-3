# Q4 – Scatter and Gather

- Root (rank 0) fills `sendBuf` with 16 integers (1..16).
- `MPI.COMM_WORLD.Scatter(...)` gives each of the 4 ranks 4 consecutive values (unit size = 4).
- Every rank doubles its 4 values locally.
