/*
 * BinaryOptimizationDemo - two bit tricks:
 *   a << 4 equals a * 16 (shifting left k bits multiplies by 2^k).
 *   n & 1 equals n % 2 (the last bit is 1 for odd numbers, 0 for even).
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/3 - Class Examples/Big-O Complexity/BinaryOptimizationDemo - Bit Shift and Mask"
 *   javac -d out src/*.java
 *   java -cp out BinaryOptimizationDemo
 */

public class BinaryOptimizationDemo {

    public static void main(String[] args) {

        // Example 1: Multiplication vs. left shift
        int a = 2;                                             // binary 10

        int multiplication = a * 16;
        int shifting = a << 4;                                 // 10 -> 100000 = 32

        System.out.println("MULTIPLICATION VS. SHIFTING");
        System.out.println("---------------------------");
        System.out.println("a = " + a);
        System.out.println("Binary of a: "
                + Integer.toBinaryString(a));
        System.out.println("a * 16 = " + multiplication);
        System.out.println("a << 4 = " + shifting);
        System.out.println("Binary result: "
                + Integer.toBinaryString(shifting));

        // Example 2: Modulo vs. bitwise AND
        int number = 33;                                       // binary 100001

        int remainder = number % 2;
        int bitwise = number & 1;                              // keep only the last bit -> 1

        System.out.println("\nMODULO VS. BITWISE AND");
        System.out.println("----------------------");
        System.out.println("Number = " + number);
        System.out.println("Binary: "
                + Integer.toBinaryString(number));
        System.out.println("number % 2 = " + remainder);
        System.out.println("number & 1 = " + bitwise);

        // Test whether the number is even or odd
        if ((number & 1) == 0) {                               // parentheses needed: == runs before &
            System.out.println("The number is even.");
        } else {
            System.out.println("The number is odd.");
        }
    }
}
