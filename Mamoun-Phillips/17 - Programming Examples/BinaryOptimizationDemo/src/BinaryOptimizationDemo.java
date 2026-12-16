/*
 * ============================================================================
 *  BinaryOptimizationDemo.java  -  bit tricks: << instead of *, & instead of %
 * ============================================================================
 *  WHAT IT DOES
 *    1) a * 16 vs. a << 4 : shifting left by k bits multiplies by 2^k
 *       (16 = 2^4), so both give the same answer.
 *    2) n % 2 vs. n & 1   : the LAST bit of a binary number is 1 for odd
 *       numbers and 0 for even numbers, so n & 1 gives the same as n % 2
 *       (for n >= 0).
 *
 *  HOW TO RUN IN VS CODE
 *    1. File > Open Folder... and pick "BinaryOptimizationDemo".
 *    2. Open src/BinaryOptimizationDemo.java and click "Run" above main().
 *
 *  HOW TO RUN IN A TERMINAL
 *    cd BinaryOptimizationDemo/src
 *    javac BinaryOptimizationDemo.java
 *    java BinaryOptimizationDemo
 *
 *  EXPECTED OUTPUT
 *    a = 2,  Binary of a: 10
 *    a * 16 = 32,  a << 4 = 32,  Binary result: 100000
 *    Number = 33,  Binary: 100001
 *    number % 2 = 1,  number & 1 = 1,  The number is odd.
 *
 *  WHY: shifts and AND are single, very cheap CPU instructions. Modern
 *       compilers often do this automatically, but it explains how numbers
 *       are stored in binary. All operations here are O(1).
 *  CAUTION: for NEGATIVE odd numbers, n % 2 is -1 but n & 1 is 1.
 * ============================================================================
 */
public class BinaryOptimizationDemo {                     // class name = file name

    public static void main(String[] args) {              // entry point

        // Example 1: Multiplication vs. left shift
        int a = 2;                                        // binary 10

        int multiplication = a * 16;                      // normal multiply -> 32
        int shifting = a << 4;                            // shift bits 4 places left: 10 -> 100000 = 32

        System.out.println("MULTIPLICATION VS. SHIFTING");
        System.out.println("---------------------------");
        System.out.println("a = " + a);
        System.out.println("Binary of a: "
                + Integer.toBinaryString(a));             // int -> String of 0s and 1s: "10"
        System.out.println("a * 16 = " + multiplication);
        System.out.println("a << 4 = " + shifting);       // same value as a * 16
        System.out.println("Binary result: "
                + Integer.toBinaryString(shifting));      // "100000"

        // Example 2: Modulo vs. bitwise AND
        int number = 33;                                  // binary 100001

        int remainder = number % 2;                       // remainder after dividing by 2 -> 1
        int bitwise = number & 1;                         // keep only the last bit -> 1

        System.out.println("\nMODULO VS. BITWISE AND");
        System.out.println("----------------------");
        System.out.println("Number = " + number);
        System.out.println("Binary: "
                + Integer.toBinaryString(number));        // "100001"
        System.out.println("number % 2 = " + remainder);
        System.out.println("number & 1 = " + bitwise);

        // Test whether the number is even or odd
        if ((number & 1) == 0) {                          // last bit 0 -> even (parentheses needed: == binds tighter than &)
            System.out.println("The number is even.");
        } else {                                          // last bit 1 -> odd
            System.out.println("The number is odd.");
        }
    }
}
