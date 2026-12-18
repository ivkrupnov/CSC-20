/*
 * QuickSortExample - quicksort with the LAST element as the pivot (Lomuto partition).
 * partition() moves smaller values to the left of the pivot and prints the array after each pass.
 * Average O(n log n), worst case O(n^2) (an already sorted array).
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/3 - Class Examples/Sorting/QuickSortExample"
 *   javac -d out src/*.java
 *   java -cp out QuickSortExample
 */

public class QuickSortExample {

    // ------------------------------------
    // QUICK SORT METHOD
    // ------------------------------------
    public static void quickSort(int[] arr, int low, int high) {

        // Continue only if there are at least two elements
        if (low < high) {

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
    public static int partition(int[] arr, int low, int high) {

        // Step 1: Select the last element as the Pivot
        int pivot = arr[high];

        System.out.println("\nPivot selected: " + pivot);

        // i keeps track of the last element smaller than pivot
        int i = low - 1;                                       // before the range: no smaller values yet

        // Step 2: Compare every element with the pivot
        for (int j = low; j < high; j++) {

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

        for (int value : arr) {
            System.out.print(value + " ");
        }

        System.out.println();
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
        printArray(numbers);                                   // 0 1 2 3 7 8 10
    }
}
