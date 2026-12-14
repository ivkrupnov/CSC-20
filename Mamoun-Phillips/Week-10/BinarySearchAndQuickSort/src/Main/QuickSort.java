package Main;

public class QuickSort {

    public static void main(String[] args) {

        int[] a = {9, 1, 8, 2, 7, 3, 6, 4, 5};

        quickSort(a, 0, a.length - 1);

        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
    }

    public static void quickSort(int[] a, int min, int max) {

        if (min < max) {

            int pivotIndex = partition(a, min, max);

            quickSort(a, min, pivotIndex - 1);
            quickSort(a, pivotIndex + 1, max);
        }
    }

    public static int partition(int[] a, int min, int max) {

        int middle = (min + max) / 2;
        int pivot = a[middle];

        swap(a, middle, min);

        int left = min;
        int right = max;

        while (left < right) {

            while (left < right && a[left] <= pivot) {
                left++;
            }

            while (a[right] > pivot) {
                right--;
            }

            if (left < right) {
                swap(a, left, right);
            }
        }

        swap(a, min, right);

        return right;
    }

    public static void swap(int[] a, int i, int j) {

        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }
}
