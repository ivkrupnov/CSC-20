/*
 * LocalFunctionExample - the "no web service" version: addNumbers() is an ordinary method in the
 * same program, so there is no server, HTTP or JSON. Compare it with the client and servers.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/2 - Assignments/Web Services - Client and Servers/Java_Local_Function"
 *   javac -d out *.java
 *   java -cp out LocalFunctionExample
 */

public class LocalFunctionExample {
    // Local method: no network or server is involved
    public static void addNumbers(double firstNumber, double secondNumber, String comment) {
        double sum = firstNumber + secondNumber;
        System.out.println("\n===== LOCAL FUNCTION RESULT =====");
        System.out.println("First Number:  " + firstNumber);
        System.out.println("Second Number: " + secondNumber);
        System.out.println("Sum:           " + sum);
        System.out.println("Comment:       " + comment);
    }

    public static void main(String[] args) {
        double firstNumber = 10;
        double secondNumber = 20;
        String comment = "Hello from local Java method";
        addNumbers(firstNumber, secondNumber, comment);        // a direct method call: no network
    }
}
