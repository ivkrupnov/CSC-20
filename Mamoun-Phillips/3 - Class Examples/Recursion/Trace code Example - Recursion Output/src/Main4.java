/*
 * What is the output of the following program?
 * Demonstrates recursion.
 *
 * Main4 - trace a recursive method. Output: 5++3++***?0>3++***
 * recurse(x): x <= 1 prints ***; otherwise an even x prints ++, an odd x prints x, and both call recurse(x - 1).
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/3 - Class Examples/Recursion/Trace code Example - Recursion Output"
 *   javac -d out src/*.java
 *   java -cp out Main4
 */

public class Main4 {
    public static void main(String[] args) {
        recurse(5);                                            // 5++3++***
        System.out.print("?0>");
        recurse(3);                                            // 3++***
    }

    public static void recurse(int x) {
        if (x <= 1) {                                          // base case
            System.out.print("***");
        } else if ((x % 2) == 0) {
            System.out.print("++");
            recurse(x - 1);
        } else {
            System.out.print(x);
            recurse(x - 1);
        }
    }
}
