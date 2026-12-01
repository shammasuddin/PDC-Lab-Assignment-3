import java.util.Arrays;

import mpi.MPI;
import mpi.MPIException;

/**
 * PDC Lab - Assignment 3, Question 4
 * Collective communication with MPI Scatter and Gather in MPJ Express.
 *
 * Root (Process 0) fills an array of 16 integers, scatters 4 integers
 * (UNIT_SIZE) to every process, each process doubles its 4 values locally,
 * and Gather() collects the doubled values back into a new buffer at root.
 *
 * Run (multicore):  mpjrun.bat -np 4 ScatterGather
 *
 * Author: Shammas Ud Din (247154), BSCYS-F24-B
 */
public class ScatterGather {

    /** Number of integers each process receives. */
    private static final int UNIT_SIZE = 4;

    /** Rank of the coordinator process. */
    private static final int ROOT = 0;

    public static void main(String[] args) throws MPIException {

        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();
        int total = size * UNIT_SIZE;          // 4 x 4 = 16 integers

        int[] sendBuf = new int[total];        // full dataset (used at root)
        int[] recvBuf = new int[UNIT_SIZE];    // local chunk on every rank
        int[] resultBuf = new int[total];      // gathered results (root)

        // Root populates the dataset with 1..16
        if (rank == ROOT) {
            for (int i = 0; i < total; i++) {
                sendBuf[i] = i + 1;
            }
            System.out.println("[Root " + rank + "] Processes = " + size
                    + ", unit size = " + UNIT_SIZE);
            System.out.println("[Root " + rank + "] Original array (" + total + " values):");
            System.out.println("         " + Arrays.toString(sendBuf));
        }

        // Scatter: root sends UNIT_SIZE consecutive elements to each rank
        MPI.COMM_WORLD.Scatter(sendBuf, 0, UNIT_SIZE, MPI.INT,
                               recvBuf, 0, UNIT_SIZE, MPI.INT, ROOT);

        System.out.println("[Rank " + rank + "] received " + Arrays.toString(recvBuf));

        // Local computation: double every received value
        for (int i = 0; i < UNIT_SIZE; i++) {
            recvBuf[i] = recvBuf[i] * 2;
        }
        System.out.println("[Rank " + rank + "] doubled  " + Arrays.toString(recvBuf));

        // Gather: every rank sends its doubled chunk back to root
        MPI.COMM_WORLD.Gather(recvBuf, 0, UNIT_SIZE, MPI.INT,
                              resultBuf, 0, UNIT_SIZE, MPI.INT, ROOT);

        if (rank == ROOT) {
            System.out.println("[Root " + rank + "] Gathered array (doubled values):");
            System.out.println("         " + Arrays.toString(resultBuf));
        }

        MPI.Finalize();
    }
}
