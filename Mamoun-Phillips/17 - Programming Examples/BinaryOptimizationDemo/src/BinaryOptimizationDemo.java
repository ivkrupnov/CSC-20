public class BinaryOptimizationDemo {

    public static void main(String[] args) {

        // Example 1: Multiplication vs. left shift
        int a = 2;

        int multiplication = a * 16;
        int shifting = a << 4;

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
        int number = 33;

        int remainder = number % 2;
        int bitwise = number & 1;

        System.out.println("\nMODULO VS. BITWISE AND");
        System.out.println("----------------------");
        System.out.println("Number = " + number);
        System.out.println("Binary: "
                + Integer.toBinaryString(number));
        System.out.println("number % 2 = " + remainder);
        System.out.println("number & 1 = " + bitwise);

        // Test whether the number is even or odd
        if ((number & 1) == 0) {
            System.out.println("The number is even.");
        } else {
            System.out.println("The number is odd.");
        }
    }
}
