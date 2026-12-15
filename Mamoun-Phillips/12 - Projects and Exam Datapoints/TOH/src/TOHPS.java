public class TOHPS {
    static int total;

    public static void TOH(int N, int A, int B, int C) {
        if (N > 0) {
            TOH(N - 1, A, C, B); // move N-1 disks from A to B using C
            total = total + 1;
            System.out.printf("\nMove disk from %d to %d", A, C);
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
        System.out.println("\n\nTotal moves = " + total);
    }
}

