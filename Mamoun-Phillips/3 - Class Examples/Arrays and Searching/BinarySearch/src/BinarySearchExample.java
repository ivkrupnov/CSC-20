/*
 * =====================================================================================
 *  BinarySearchExample.java  -  binary search that PRINTS every middle it checks
 * =====================================================================================
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/3 - Class Examples/Arrays and Searching/BinarySearch"
 *    javac -d out src/*.java
 *    java -cp out BinarySearchExample
 *
 *  TRACE target 30 in {5,10,15,20,25,30,35,40,45} (indexes 0..8):
 *    left=0 right=8 -> mid=4 (25)  30 > 25 -> left = 5
 *    left=5 right=8 -> mid=6 (35)  30 < 35 -> right = 5
 *    left=5 right=5 -> mid=5 (30)  found -> "Element found at index: 5"
 *  Time: O(log n). Requires a SORTED array.
 * =====================================================================================
 */

public class BinarySearchExample {

    // Binary Search method
    // Inputs: sorted array + target.  Returns: index of target, or -1.
    public static int binarySearch(int[] arr, int target) {

        // Step 1: Define the search boundaries
        int left = 0;                 // First index
        int right = arr.length - 1;   // Last index

        // Step 2: Continue while there is a search area
        while (left <= right) {

            // Step 3: Calculate the middle index
            int mid = left + (right - left) / 2;                   // same as (left+right)/2 but cannot overflow

            System.out.println("Checking index: " + mid);          // show the trace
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

        int target = 30;                                           // value to look for

        // Call Binary Search
        int result = binarySearch(numbers, target);                // returns 5

        // Display the result
        if (result != -1) {                                        // -1 means not found
            System.out.println("Element found at index: " + result);
        } else {
            System.out.println("Element not found!");
        }
    }
}
