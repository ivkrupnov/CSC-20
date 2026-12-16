/*
 *  LocalFunctionExample.java  -  the "no web service" version: just call a method directly.
 *
 *  Compare with the web-service projects: here addNumbers() runs inside the SAME program,
 *  so there is no server, no HTTP, no JSON - the call is a normal Java method call.
 *  HOW TO RUN IN VS CODE: open the Java_Local_Function folder, open this file, click "Run".
 *  TERMINAL:  javac LocalFunctionExample.java   then   java LocalFunctionExample
 *  Output: First 10.0, Second 20.0, Sum 30.0, Comment "Hello from local Java method".  O(1).
 */
public class LocalFunctionExample {
    // Local method: no network or server is involved
    // Inputs: two numbers and a comment.  Prints them and their sum.
    public static void addNumbers(double firstNumber, double secondNumber, String comment) {
        double sum = firstNumber + secondNumber;                   // 10.0 + 20.0 = 30.0
        System.out.println("\n===== LOCAL FUNCTION RESULT =====");
        System.out.println("First Number:  " + firstNumber);
        System.out.println("Second Number: " + secondNumber);
        System.out.println("Sum:           " + sum);
        System.out.println("Comment:       " + comment);
    }

    public static void main(String[] args) {
        double firstNumber = 10;                                   // int 10 is widened to double 10.0
        double secondNumber = 20;
        String comment = "Hello from local Java method";
        addNumbers(firstNumber, secondNumber, comment);            // direct method call - no network
    }
}
