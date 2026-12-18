/*
 * QuickSort - recursive quicksort using the middle element as the pivot.
 * partition() puts the pivot in its final place with smaller values left and larger right;
 * then each side is sorted the same way. Average O(n log n), worst case O(n^2).
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/2 - Assignments/Binary Search and Quick Sort"
 *   javac -d out src/Main/*.java
 *   java -cp out Main.QuickSort
 */

package Main;

public class QuickSort {

    public static void main(String[] args) {

        int[] a = {9, 1, 8, 2, 7, 3, 6, 4, 5};

        quickSort(a, 0, a.length - 1);

        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
    }

    // Sorts a[min..max] (inclusive) in place.
    public static void quickSort(int[] a, int min, int max) {

        if (min < max) {                                       // two or more elements (otherwise: base case)

            int pivotIndex = partition(a, min, max);           // pivot is now in its final place

            quickSort(a, min, pivotIndex - 1);                 // sort the left side
            quickSort(a, pivotIndex + 1, max);                 // sort the right side
        }
    }

    // Rearranges a[min..max] around a pivot and returns the pivot's final index. O(n) for n = max-min+1.
    public static int partition(int[] a, int min, int max) {

        int middle = (min + max) / 2;                          // middle element as pivot
        int pivot = a[middle];

        swap(a, middle, min);                                  // park the pivot at the front

        int left = min;                                        // moves right, looking for values > pivot
        int right = max;                                       // moves left, looking for values <= pivot

        while (left < right) {

            while (left < right && a[left] <= pivot) {
                left++;
            }

            while (a[right] > pivot) {
                right--;
            }

            if (left < right) {
                swap(a, left, right);                          // both are on the wrong side: swap
            }
        }

        swap(a, min, right);                                   // pivot into its final spot

        return right;
    }

    // Exchanges a[i] and a[j]. O(1).
    public static void swap(int[] a, int i, int j) {

        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }
}
