import mpi.MPI;
import mpi.MPIException;

/**
 * PDC Lab - Assignment 3, Question 1
 * Small program used to practise the MPJ Express debugging workflow.
 *
 * Put a breakpoint on the line marked "BREAKPOINT" and start the
 * MPJ Express Application in Debug mode with the parameter debug = 8000.
 * In the Debug perspective every rank appears as its own thread, so you
 * can Step Into (F5), Step Over (F6) and Step Return (F7) per process.
 *
 * Author: Shammas Ud Din (247154), BSCYS-F24-B
 */
public class DebugDemo {

    public static void main(String[] args) throws MPIException {
        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        int partial = computePartialSum(rank, size);   // BREAKPOINT
        System.out.println("Rank " + rank + " of " + size
                + " -> partial sum = " + partial);

        MPI.Finalize();
    }

    /** Each rank adds the numbers 1..100 that belong to it (cyclic split). */
    private static int computePartialSum(int rank, int size) {
        int sum = 0;
        for (int i = rank + 1; i <= 100; i += size) {
            sum += i;
        }
        return sum;
    }
}
