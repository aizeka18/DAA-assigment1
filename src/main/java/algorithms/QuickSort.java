package algorithms;

import metrics.Metrics;
import java.util.Random;

public class QuickSort {
    private static final Random RANDOM = new Random();
    private static final int INSERTION_CUTOFF = 16;

    public static void sort(int[] array) {
        Metrics.reset();
        Metrics.get().startTimer();

        if (array == null || array.length <= 1) {
            Metrics.get().stopTimer();
            return;
        }

        shuffle(array);
        sort(array, 0, array.length - 1);

        Metrics.get().stopTimer();
    }

    private static void sort(int[] array, int left, int right) {
        Metrics.get().enterRecursion();

        while (right - left > INSERTION_CUTOFF) {
            int pivotIndex = partition(array, left, right);

            if (pivotIndex - left < right - pivotIndex) {
                sort(array, left, pivotIndex - 1);
                left = pivotIndex + 1;
            } else {
                sort(array, pivotIndex + 1, right);
                right = pivotIndex - 1;
            }
        }

        insertionSort(array, left, right);
        Metrics.get().exitRecursion();
    }

    private static int partition(int[] array, int left, int right) {
        int pivotIndex = left + RANDOM.nextInt(right - left + 1);
        int pivot = array[pivotIndex];

        // Move pivot to end for simpler partitioning
        swap(array, pivotIndex, right);

        int i = left;
        for (int j = left; j < right; j++) {
            Metrics.get().recordComparison();
            if (array[j] <= pivot) {
                swap(array, i, j);
                i++;
            }
        }

        swap(array, i, right);
        return i;
    }
    private static void shuffle(int[] array) {
        for (int i = array.length - 1; i > 0; i--) {
            int j = RANDOM.nextInt(i + 1);
            swap(array, i, j);
        }
    }

    private static void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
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