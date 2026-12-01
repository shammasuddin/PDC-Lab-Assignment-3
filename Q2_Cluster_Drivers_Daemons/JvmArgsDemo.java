import mpi.MPI;
import mpi.MPIException;

/**
 * PDC Lab - Assignment 3, Question 2
 * Shows how JVM memory options and application arguments reach each
 * MPJ Express process.
 *
 * Run:  mpjrun.bat -np 2 -Xms256M -Xmx512M JvmArgsDemo alpha beta gamma
 *
 * -Xms/-Xmx are given before the class name, so mpjrun passes them to the
 * JVM of every process. Words after the class name are application
 * arguments; MPI.Init() strips the MPJ runtime arguments and returns only
 * the user arguments.
 *
 * Author: Shammas Ud Din (247154), BSCYS-F24-B
 */
public class JvmArgsDemo {

    public static void main(String[] args) throws MPIException {
        String[] appArgs = MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();
        long maxHeapMb = Runtime.getRuntime().maxMemory() / (1024 * 1024);

        StringBuilder sb = new StringBuilder();
        for (String a : appArgs) {
            sb.append(a).append(' ');
        }

        System.out.println("Rank " + rank + "/" + size
                + " | max heap = " + maxHeapMb + " MB"
                + " | app args (" + appArgs.length + ") = " + sb.toString().trim());

        MPI.Finalize();
    }
}
