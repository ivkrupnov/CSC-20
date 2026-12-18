/*
 * Midterm Q3 - trace a tricky nested loop.
 * Outer loop i = 0..4; the inner loop starts j at 2 and sets j = j^i each time. For i = 0 and 1, j^i
 * would never grow, so the code breaks out after one step. It prints every step and "Total operations: 6".
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/4 - Midterm Exam/Q3 - SimpleNestedLoopExample"
 *   javac -d out src/*.java
 *   java -cp out Main
 */

public class Main {
    public static void main(String[] args) {

        int operation = 0;                                     // counts the inner-loop steps
        int n = 5;

        for (int i = 0; i < n; i++) {

            for (int j = 2; j < n; j = (int) Math.pow(j, i)) {  // j = j^i; Math.pow returns a double, so cast to int

                int val = j * i;
                operation++;

                System.out.println(
                        operation + " > i=" + i
                                + " j=" + j
                                + " val=" + val
                );

                // Prevent an infinite loop if j does not increase
                if (i == 0 || i == 1) {                        // j^0 = 1 and j^1 = j: j would never reach n
                    break;
                }
            }
        }

        System.out.println("Total operations: " + operation);  // 6
    }
}
