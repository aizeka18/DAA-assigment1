package algorithms;

import metrics.Metrics;
import java.util.Arrays;

public class MergeSort {
    private static final int INSERTION_CUTOFF = 16;

    public static void sort(int[] array) {
        Metrics.reset();
        Metrics.get().startTimer();

        if (array == null || array.length <= 1) {
            Metrics.get().stopTimer();
            return;
        }

        int[] buffer = new int[array.length];
        sort(array, 0, array.length - 1, buffer);

        Metrics.get().stopTimer();
    }

    // В MergeSort.java улучшаем проверку для уже отсортированных массивов:

    private static void sort(int[] array, int left, int right, int[] buffer) {
        Metrics.get().enterRecursion();

        if (right - left + 1 <= INSERTION_CUTOFF) {
            insertionSort(array, left, right);
            Metrics.get().exitRecursion();
            return;
        }

        int mid = left + (right - left) / 2;
        sort(array, left, mid, buffer);
        sort(array, mid + 1, right, buffer);

        // Skip merge if already sorted
        if (array[mid] <= array[mid + 1]) {
            Metrics.get().exitRecursion();
            return;
        }

        merge(array, left, mid, right, buffer);
        Metrics.get().exitRecursion();
    }

    private static void merge(int[] array, int left, int mid, int right, int[] buffer) {
        System.arraycopy(array, left, buffer, left, right - left + 1);
        Metrics.get().recordAllocation();

        int i = left, j = mid + 1, k = left;
        while (i <= mid && j <= right) {
            Metrics.get().recordComparison();
            if (buffer[i] <= buffer[j]) {
                array[k++] = buffer[i++];
            } else {
                array[k++] = buffer[j++];
            }
        }

        while (i <= mid) array[k++] = buffer[i++];
        while (j <= right) array[k++] = buffer[j++];
    }

    private static void insertionSort(int[] array, int left, int right) {
        for (int i = left + 1; i <= right; i++) {
            int key = array[i];
            int j = i - 1;

            while (j >= left) {
                Metrics.get().recordComparison();
                if (array[j] > key) {
                    array[j + 1] = array[j];
                    j--;
                } else {
                    break;
                }
            }
            array[j + 1] = key;
        }
    }
}