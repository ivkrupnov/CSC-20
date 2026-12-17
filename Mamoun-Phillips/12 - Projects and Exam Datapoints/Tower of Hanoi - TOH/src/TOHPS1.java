/*
 * =====================================================================================
 *  TOHPS1.java  -  Tower of Hanoi with RECURSION  (same file as Midterm Q4)
 * =====================================================================================
 *  PROBLEM: move N disks from peg A (1) to peg C (3) using peg B (2), one disk at a
 *  time, never putting a bigger disk on a smaller one.
 *
 *  RECURSIVE IDEA for N disks:
 *    1) move the top N-1 disks from A to B (using C as the spare)
 *    2) move the biggest disk from A to C          <- the printf line
 *    3) move the N-1 disks from B to C (using A as the spare)
 *  BASE CASE: N == 0 -> do nothing (the "if (N > 0)" check stops the recursion).
 *
 *  MOVES: 2^N - 1   -> N = 3 gives 7 moves.   TIME COMPLEXITY: O(2^N).
 *  Recursion depth (program stack) = N, so extra memory is O(N).
 *  OUTPUT for N = 3:  1->3, 1->2, 3->2, 1->3, 2->1, 2->3, 1->3   Total moves = 7
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/12 - Projects and Exam Datapoints/Tower of Hanoi - TOH"
 *    javac -d out src/*.java
 *    java -cp out TOHPS1
 * =====================================================================================
 */
public class TOHPS1 {
    static int total;                                              // counts moves; static ints start at 0

    // Moves N disks from peg A to peg C using peg B as the helper.
    public static void TOH(int N, int A, int B, int C) {
        if (N > 0) {                                               // base case is N == 0: nothing to move
            TOH(N - 1, A, C, B); // move N-1 disks from A to B using C
            total = total + 1;                                     // one more move made
            System.out.printf("\nMove disk from %d to %d", A, C);  // move the largest remaining disk A -> C
            TOH(N - 1, B, A, C); // move N-1 disks from B to C using A
        }
    }

    public static void main(String[] args) {
        int N = 3;  // number of disks
        int A = 1;  // source peg
        int B = 2;  // auxiliary peg
        int C = 3;  // destination peg

        System.out.println("Tower of Hanoi with " + N + " disks:");
        TOH(N, A, B, C);                                           // start the recursion
        System.out.println("\n\nTotal moves = " + total);          // 2^3 - 1 = 7
    }
}
