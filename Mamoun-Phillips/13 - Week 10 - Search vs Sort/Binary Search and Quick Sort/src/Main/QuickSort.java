/*
 * =====================================================================================
 *  QuickSort.java  -  recursive quicksort (middle element as pivot)
 * =====================================================================================
 *  HOW TO RUN IN VS CODE
 *    Open the "Binary Search and Quick Sort" folder, open src/Main/QuickSort.java, click "Run".
 *  TERMINAL:  javac -d bin src/Main/*.java   then   java -cp bin Main.QuickSort
 *  OUTPUT:  1 2 3 4 5 6 7 8 9
 *
 *  IDEA (divide and conquer)
 *    1) partition: pick a pivot, move everything <= pivot to its left and > pivot to its
 *       right; the pivot ends up in its FINAL sorted position.
 *    2) recursively quicksort the left part and the right part.
 *    BASE CASE: a range with 0 or 1 elements (min >= max) is already sorted.
 *  TIME: O(n log n) average, O(n^2) worst case (bad pivots every time).  In place.
 *
 *  TRACE of the FIRST partition on {9,1,8,2,7,3,6,4,5} (min=0, max=8):
 *    middle=4, pivot=7, swap pivot to the front -> {7,1,8,2,9,3,6,4,5}
 *    left stops at 8 (idx 2), right stops at 5 (idx 8) -> swap -> {7,1,5,2,9,3,6,4,8}
 *    left stops at 9 (idx 4), right stops at 4 (idx 7) -> swap -> {7,1,5,2,4,3,6,9,8}
 *    left stops at idx 7, right stops at idx 6 -> they crossed, loop ends
 *    swap pivot into place (idx 0 <-> idx 6) -> {6,1,5,2,4,3,7,9,8}; return 6
 *    Now 7 is final; quicksort {6,1,5,2,4,3} and {9,8}.
 * =====================================================================================
 */
package Main;                                                      // package = folder src/Main

public class QuickSort {

    public static void main(String[] args) {

        int[] a = {9, 1, 8, 2, 7, 3, 6, 4, 5};                     // unsorted input

        quickSort(a, 0, a.length - 1);                             // sort the whole array (indexes 0..8)

        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");                          // print the sorted array
        }
    }

    // Sorts a[min..max] (inclusive) in place.
    public static void quickSort(int[] a, int min, int max) {

        if (min < max) {                                           // 2+ elements -> work to do (else base case)

            int pivotIndex = partition(a, min, max);               // pivot now sits at its final index

            quickSort(a, min, pivotIndex - 1);                     // sort everything left of the pivot
            quickSort(a, pivotIndex + 1, max);                     // sort everything right of the pivot
        }
    }

    // Rearranges a[min..max] around a pivot and returns the pivot's final index. O(n) for n = max-min+1.
    public static int partition(int[] a, int min, int max) {

        int middle = (min + max) / 2;                              // choose the MIDDLE element as pivot
        int pivot = a[middle];

        swap(a, middle, min);                                      // park the pivot at the front out of the way

        int left = min;                                            // scans right looking for values > pivot
        int right = max;                                           // scans left looking for values <= pivot

        while (left < right) {

            while (left < right && a[left] <= pivot) {             // skip values that already belong on the left
                left++;
            }

            while (a[right] > pivot) {                             // skip values that already belong on the right
                right--;                                           // (stops at index min at the latest, since a[min] == pivot)
            }

            if (left < right) {                                    // both found a misplaced value
                swap(a, left, right);                              // swap them to the correct sides
            }
        }

        swap(a, min, right);                                       // move the pivot from the front into its final spot

        return right;                                              // the pivot's index
    }

    // Exchanges a[i] and a[j]. O(1).
    public static void swap(int[] a, int i, int j) {

        int temp = a[i];                                           // save a[i]
        a[i] = a[j];                                               // overwrite a[i]
        a[j] = temp;                                               // put the saved value in a[j]
    }
}
