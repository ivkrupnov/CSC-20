/*
 * =====================================================================================
 *  addition.java  -  console calculator: two integers + an operation word
 * =====================================================================================
 *  WHAT THIS PROGRAM DOES
 *    Asks for two whole numbers and one word (add, subtract, multiply, divide), calls the
 *    matching static method, and prints the answer. additionGUI.java reuses the four
 *    methods below (addition.add, addition.substract, ...).
 *    NOTE: the class name is lowercase "addition", so the file must be addition.java.
 *    The method name "substract" is spelled that way in the code - keep it the same or
 *    additionGUI.java will not compile.
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/19 - Object Oriented Projects - Speech to Text, TTS, LLM API and Object, Cloud Object Googel API/CSC-20-Calculator-Projects/CSC-20 Addition of Two Numbers Java"
 *    javac -d out *.java
 *    java -cp out addition
 *  Example: 7 <Enter> 3 <Enter> multiply <Enter>   ->  The product is: 21
 *
 *  Edge cases: typing a non-number throws InputMismatchException; "divide" with 0 as the
 *  second number throws ArithmeticException (/ by zero). An unknown word prints nothing.
 *  Time: every operation is O(1).
 * =====================================================================================
 */
import java.util.Scanner;                                          // Scanner reads what the user types

public class addition {                                            // class name must match the file name
    public static void main(String[] args) {                       // program starts here

        // Scanner reads text and numbers entered by the user in the console.
        Scanner scanner = new Scanner(System.in);                  // System.in = the keyboard

        // Ask for the first number and store it in num1.
        System.out.println("Please input the first digit: ");      // prompt
        int num1 = scanner.nextInt();                              // read an int (e.g. 7)

        // Ask for the second number and store it in num2.
        System.out.println("Please input the second digit: ");
        int num2 = scanner.nextInt();                              // read an int (e.g. 3)

        // Ask the user to choose an operation using an lowercase word.
        System.out.println("Please input the operation you want to perform (add, subtract, multiply, divide): ");
        String chosenOperation = scanner.next();                   // read one word (e.g. "multiply")

        // Check which operation the user entered and call the matching method.
        if (chosenOperation.equals("add")) {                       // .equals compares string CONTENT (never use == for strings)
            int sum = add(num1, num2);                             // call add()
            System.out.println("The sum is: " + sum);
        } else if (chosenOperation.equals("subtract")) {
            int difference = substract(num1, num2);                // call substract()
            System.out.println("The difference is: " + difference);
        } else if (chosenOperation.equals("multiply")) {
            int product = multiply(num1, num2);                    // call multiply()
            System.out.println("The product is: " + product);
        } else if (chosenOperation.equals("divide")) {
            int quotient = divide(num1, num2);                     // call divide() - integer division
            System.out.println("The quotient is: " + quotient);
        }                                                          // any other word: nothing is printed

        // Close the Scanner after all input has been read.
        scanner.close();                                           // free the input resource
    }

    // Add two integers and return their sum.
    // Inputs: num1, num2.  Returns: num1 + num2.  O(1).
    public static int add(int num1, int num2) {

        int sum = num1 + num2;                                     // compute the sum

        return sum;                                                // send it back to the caller
    }

    // Subtract num2 from num1 and return the difference.
    // Returns: num1 - num2.  O(1).
    public static int substract(int num1, int num2) {

        int sum = num1 - num2;                                     // (variable is named "sum" but holds the difference)

        return sum;
    }

    // Multiply two integers and return their product.
    // Returns: num1 * num2.  O(1).
    public static int multiply(int num1, int num2) {

        int sum = num1 * num2;                                     // holds the product

        return sum;
    }

    // Divide num1 by num2 and return the integer quotient.
    // Integer division drops the remainder: 7 / 2 = 3.  num2 == 0 throws ArithmeticException.  O(1).
    public static int divide(int num1, int num2) {

        int sum = num1 / num2;                                     // holds the whole-number quotient

        return sum;
    }
}