/*
 * BinarySearchExample - binary search that prints every middle index it checks,
 * so you can trace how the search range halves each step. Finds 30 at index 5.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/3 - Class Examples/Arrays and Searching/BinarySearch"
 *   javac -d out src/*.java
 *   java -cp out BinarySearchExample
 */

public class BinarySearchExample {

    // Binary Search method
    public static int binarySearch(int[] arr, int target) {

        // Step 1: Define the search boundaries
        int left = 0;                 // First index
        int right = arr.length - 1;   // Last index

        // Step 2: Continue while there is a search area
        while (left <= right) {

            // Step 3: Calculate the middle index
            int mid = left + (right - left) / 2;               // same as (left + right) / 2, but cannot overflow

            System.out.println("Checking index: " + mid);
            System.out.println("Middle value: " + arr[mid]);

            // Step 4: Check if the middle element is the target
            if (arr[mid] == target) {
                return mid;  // Element found! Return its index
            }

            // Step 5: If target is smaller, search LEFT half
            else if (target < arr[mid]) {

                // Ignore the middle element and right half
                right = mid - 1;
            }

            // Step 6: If target is larger, search RIGHT half
            else {

                // Ignore the middle element and left half
                left = mid + 1;
            }
        }

        // Step 7: Element was not found
        return -1;
    }

    public static void main(String[] args) {

        // IMPORTANT: Array must be sorted
        int[] numbers = {5, 10, 15, 20, 25, 30, 35, 40, 45};

        int target = 30;

        // Call Binary Search
        int result = binarySearch(numbers, target);

        // Display the result
        if (result != -1) {
            System.out.println("Element found at index: " + result);
        } else {
            System.out.println("Element not found!");
        }
    }
}
