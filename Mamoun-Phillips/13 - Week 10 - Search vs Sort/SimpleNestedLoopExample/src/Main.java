
public class Main {
    public static void main(String[] args) {

        int operation = 0;
        int n = 5;

        for (int i = 0; i < n; i++) {

            for (int j = 2; j < n; j = (int) Math.pow(j, i)) {

                int val = j * i;
                operation++;

                System.out.println(
                        operation + " > i=" + i
                                + " j=" + j
                                + " val=" + val
                );

                // Prevent an infinite loop if j does not increase
                if (i == 0 || i == 1) {
                    break;
                }
            }
        }

        System.out.println("Total operations: " + operation);
    }
}
