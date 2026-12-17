// What is the output of the following program?
// Demonstrates recursion.
//
// TERMINAL (from the CSC-20 folder):
//   cd "Mamoun-Phillips/13 - Week 10 - Search vs Sort/Trace code Example - Recursion Output"
//   javac -d out src/*.java
//   java -cp out Main4
//
// TRACE (each line is one call on the program stack):
//   recurse(5): 5 is odd  -> print "5",   call recurse(4)
//   recurse(4): 4 is even -> print "++",  call recurse(3)
//   recurse(3): 3 is odd  -> print "3",   call recurse(2)
//   recurse(2): 2 is even -> print "++",  call recurse(1)
//   recurse(1): x <= 1    -> print "***"  (BASE CASE - stops the recursion)
//   main prints "?0>"
//   recurse(3) -> "3", recurse(2) -> "++", recurse(1) -> "***"
// OUTPUT:  5++3++***?0>3++***
// Time: O(x) - one call per value from x down to 1. Stack depth is also O(x).
public class Main4 {
    public static void main(String[] args) {
        recurse(5);                                                // prints 5++3++***
        System.out.print("?0>");                                   // separator
        recurse(3);                                                // prints 3++***
    }

    public static void recurse(int x) {
        if (x <= 1) {                                              // BASE CASE
            System.out.print("***");
        } else if ((x % 2) == 0) {                                 // even (remainder 0 when divided by 2)
            System.out.print("++");
            recurse(x - 1);                                        // recursive call with a smaller value
        } else {                                                   // odd
            System.out.print(x);
            recurse(x - 1);
        }
    }
}
