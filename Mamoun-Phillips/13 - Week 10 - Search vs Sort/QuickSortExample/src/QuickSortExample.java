/*
 * =====================================================================================
 *  QuickSortExample.java  -  quicksort with the LAST element as pivot (Lomuto partition)
 * =====================================================================================
 *  HOW TO RUN IN VS CODE: open the QuickSortExample folder, open src/QuickSortExample.java, click "Run".
 *  TERMINAL:  javac -d out src/*.java   then   java -cp out QuickSortExample
 *
 *  TRACE of the FIRST partition on {8, 3, 1, 7, 0, 10, 2}, pivot = 2 (last), i = -1:
 *    j=0: 8 > 2 skip      j=1: 3 > 2 skip
 *    j=2: 1 <= 2 -> i=0, swap arr[0],arr[2] -> {1, 3, 8, 7, 0, 10, 2}
 *    j=3: 7 > 2 skip
 *    j=4: 0 <= 2 -> i=1, swap arr[1],arr[4] -> {1, 0, 8, 7, 3, 10, 2}
 *    j=5: 10 > 2 skip
 *    put pivot at i+1 = 2: swap arr[2],arr[6] -> {1, 0, 2, 7, 3, 10, 8}; return 2
 *    Everything left of index 2 is <= 2, everything right is > 2.
 *  TIME: O(n log n) average, O(n^2) worst case (e.g. already-sorted input with last pivot).
 * =====================================================================================
 */

public class QuickSortExample {

    // ------------------------------------
    // QUICK SORT METHOD
    // ------------------------------------
    // Sorts arr[low..high] in place.
    public static void quickSort(int[] arr, int low, int high) {

        // Continue only if there are at least two elements
        if (low < high) {                                          // base case: 0 or 1 element -> already sorted

            // Step 1: Partition the array
            // The pivot will be placed in its correct position
            int pivotIndex = partition(arr, low, high);

            // Step 2: Sort the LEFT side of the pivot
            quickSort(arr, low, pivotIndex - 1);

            // Step 3: Sort the RIGHT side of the pivot
            quickSort(arr, pivotIndex + 1, high);
        }
    }

    // ------------------------------------
    // PARTITION METHOD
    // ------------------------------------
    // Returns the final index of the pivot. O(high - low).
    public static int partition(int[] arr, int low, int high) {

        // Step 1: Select the last element as the Pivot
        int pivot = arr[high];

        System.out.println("\nPivot selected: " + pivot);

        // i keeps track of the last element smaller than pivot
        int i = low - 1;                                           // starts BEFORE the range (no small elements yet)

        // Step 2: Compare every element with the pivot
        for (int j = low; j < high; j++) {                         // j scans every element except the pivot

            // If current element is smaller than or equal to pivot
            if (arr[j] <= pivot) {

                // Move boundary of smaller elements one position right
                i++;

                // Swap arr[i] and arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // Step 3: Place pivot after all smaller elements
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        // Step 4: Display the array after partitioning
        System.out.print("After partition: ");
        printArray(arr);

        // Return the final position of the pivot
        return i + 1;
    }

    // ------------------------------------
    // PRINT ARRAY METHOD
    // ------------------------------------
    public static void printArray(int[] arr) {

        for (int value : arr) {                                    // each element
            System.out.print(value + " ");
        }

        System.out.println();                                      // newline at the end
    }

    // ------------------------------------
    // MAIN METHOD
    // ------------------------------------
    public static void main(String[] args) {

        int[] numbers = {8, 3, 1, 7, 0, 10, 2};

        System.out.println("Original Array:");
        printArray(numbers);

        // Start Quick Sort from index 0 to last index
        quickSort(numbers, 0, numbers.length - 1);

        System.out.println("\nFinal Sorted Array:");
        printArray(numbers);                                       // 0 1 2 3 7 8 10
    }
}
