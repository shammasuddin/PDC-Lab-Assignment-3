import mpi.MPI;
import mpi.MPIException;

/**
 * PDC Lab - Assignment 3, Question 3
 * Point-to-point Ping-Pong between two MPJ Express processes.
 *
 * Process 0 starts an integer counter at 0 and sends it to Process 1.
 * Process 1 receives it, adds 1 and sends it back to Process 0.
 * The exchange repeats until the counter reaches LIMIT (10),
 * after which both processes leave the loop and call MPI.Finalize().
 *
 * Run (multicore):  mpjrun.bat -np 2 PingPong
 *
 * Author: Shammas Ud Din (247154), BSCYS-F24-B
 */
public class PingPong {

    /** Counter value at which both processes stop exchanging messages. */
    private static final int LIMIT = 10;

    /** Message tag used for the "ping" (0 -> 1) direction. */
    private static final int PING_TAG = 100;

    /** Message tag used for the "pong" (1 -> 0) direction. */
    private static final int PONG_TAG = 200;

    public static void main(String[] args) throws MPIException {

        // ---------- Stage 1: initialise the MPI environment ----------
        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();   // id of this process
        int size = MPI.COMM_WORLD.Size();   // total processes in COMM_WORLD
        String node = MPI.Get_processor_name();

        if (size != 2) {
            if (rank == 0) {
                System.out.println("PingPong needs exactly 2 processes, but got "
                        + size + ". Run with -np 2.");
            }
            MPI.Finalize();
            return;
        }

        System.out.println("[Rank " + rank + "] started on " + node
                + " (communicator size = " + size + ")");

        // One-element buffer: MPJ Express sends/receives Java arrays.
        int[] counter = new int[1];

        // ---------- Stage 2: exchange data (ping-pong loop) ----------
        if (rank == 0) {
            counter[0] = 0;   // Process 0 initialises the counter
            while (counter[0] < LIMIT) {
                System.out.println("[Rank 0] PING -> sending counter = "
                        + counter[0] + " to Rank 1");
                MPI.COMM_WORLD.Send(counter, 0, 1, MPI.INT, 1, PING_TAG);

                MPI.COMM_WORLD.Recv(counter, 0, 1, MPI.INT, 1, PONG_TAG);
                System.out.println("[Rank 0] PONG <- received counter = "
                        + counter[0] + " from Rank 1");
            }
            System.out.println("[Rank 0] Threshold " + LIMIT
                    + " reached. Ping-Pong finished.");
        } else {
            while (counter[0] < LIMIT) {
                MPI.COMM_WORLD.Recv(counter, 0, 1, MPI.INT, 0, PING_TAG);
                System.out.println("[Rank 1] received counter = " + counter[0]
                        + ", incrementing to " + (counter[0] + 1));
                counter[0] = counter[0] + 1;   // Process 1 increments by 1
                MPI.COMM_WORLD.Send(counter, 0, 1, MPI.INT, 0, PONG_TAG);
            }
            System.out.println("[Rank 1] Final counter = " + counter[0]
                    + ". Exiting loop.");
        }

        // ---------- Stage 3: exit cleanly ----------
        MPI.Finalize();
        System.out.println("[Rank " + rank + "] MPI.Finalize() done - terminated cleanly.");
    }
}
