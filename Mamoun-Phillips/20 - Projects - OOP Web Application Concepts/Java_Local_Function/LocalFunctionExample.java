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
        addNumbers(firstNumber, secondNumber, comment);
    }
}
