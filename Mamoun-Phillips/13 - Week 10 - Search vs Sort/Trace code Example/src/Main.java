// What is the output of the following program?
// Demonstrates recursion.
public class Main {
    public static void main(String[] args) {
        recurse(5);
        System.out.print("?0>");
        recurse(3);
    }

    public static void recurse(int x) {
        if (x <= 1) {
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
