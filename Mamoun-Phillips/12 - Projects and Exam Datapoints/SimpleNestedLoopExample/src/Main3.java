/*
 * =====================================================================================
 *  Main3.java  -  tracing a tricky nested loop  (same file as Midterm Q3)
 * =====================================================================================
 *  WHAT THIS PROGRAM DOES
 *    Runs an outer loop i = 0..4 and an inner loop where j starts at 2 and jumps to
 *    j^i (j to the power i) each time. It counts and prints every inner-loop step.
 *
 *  FULL TRACE (n = 5)  -> 6 operations in total
 *    i=0: j=2 -> op 1 (val 0)  -> break (i==0, because 2^0 = 1 would loop forever)
 *    i=1: j=2 -> op 2 (val 2)  -> break (i==1, because 2^1 = 2 never grows)
 *    i=2: j=2 -> op 3 (val 4)  -> j = 2^2 = 4
 *         j=4 -> op 4 (val 8)  -> j = 4^2 = 16, 16 < 5 is false -> inner loop ends
 *    i=3: j=2 -> op 5 (val 6)  -> j = 2^3 = 8 -> ends
 *    i=4: j=2 -> op 6 (val 8)  -> j = 2^4 = 16 -> ends
 *  COMPLEXITY: because j grows like repeated powers, the inner loop only runs about
 *    log(log n) times, so the total is about O(n log log n) - far less than O(n^2).
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/12 - Projects and Exam Datapoints/SimpleNestedLoopExample"
 *    javac -d out src/*.java
 *    java -cp out Main3
 * =====================================================================================
 */

public class Main3 {
    public static void main(String[] args) {

        int operation = 0;                                         // counts how many times the inner body runs
        int n = 5;                                                 // loop limit

        for (int i = 0; i < n; i++) {                              // outer loop: i = 0, 1, 2, 3, 4

            for (int j = 2; j < n; j = (int) Math.pow(j, i)) {     // inner loop: start at 2, then j = j^i (pow returns double, so cast to int)

                int val = j * i;                                   // a sample calculation using both counters
                operation++;                                       // count this step

                System.out.println(                                // e.g. "3 > i=2 j=2 val=4"
                        operation + " > i=" + i
                                + " j=" + j
                                + " val=" + val
                );

                // Prevent an infinite loop if j does not increase
                if (i == 0 || i == 1) {                            // j^0 = 1 and j^1 = j -> j would never reach n
                    break;                                         // exit the inner loop now
                }
            }
        }

        System.out.println("Total operations: " + operation);      // prints 6
    }
}
