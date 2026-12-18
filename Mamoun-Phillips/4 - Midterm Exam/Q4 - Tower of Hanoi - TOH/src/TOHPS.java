/*
 * Midterm Q4 - Tower of Hanoi with recursion.
 * To move N disks from peg 1 to peg 3: move N-1 disks to peg 2, move the biggest disk to peg 3,
 * then move the N-1 disks onto it. Base case: N == 0. 2^N - 1 moves (7 for 3 disks), O(2^N).
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/4 - Midterm Exam/Q4 - Tower of Hanoi - TOH"
 *   javac -d out src/*.java
 *   java -cp out TOHPS
 */

public class TOHPS {
    static int total;                                          // static ints start at 0

    public static void TOH(int N, int A, int B, int C) {
        if (N > 0) {                                           // base case: N == 0, nothing to move
            TOH(N - 1, A, C, B); // move N-1 disks from A to B using C
            total = total + 1;
            System.out.printf("\nMove disk from %d to %d", A, C);  // move the biggest remaining disk
            TOH(N - 1, B, A, C); // move N-1 disks from B to C using A
        }
    }

    public static void main(String[] args) {
        int N = 3;  // number of disks
        int A = 1;  // source peg
        int B = 2;  // auxiliary peg
        int C = 3;  // destination peg

        System.out.println("Tower of Hanoi with " + N + " disks:");
        TOH(N, A, B, C);
        System.out.println("\n\nTotal moves = " + total);      // 2^3 - 1 = 7
    }
}
