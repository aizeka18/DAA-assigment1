package algorithms;

import metrics.Metrics;
import util.ArrayUtils;
import java.util.Arrays;

public class DeterministicSelect {

    public static int select(int[] array, int k) {
        Metrics.reset();
        Metrics.get().startTimer();

        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Array cannot be null or empty");
        }
        if (k < 0 || k >= array.length) {
            throw new IllegalArgumentException("k out of bounds: " + k);
        }

        int[] copy = array.clone();
        int result = selectRecursive(copy, 0, copy.length - 1, k);

        Metrics.get().stopTimer();
        return result;
    }

    private static int selectRecursive(int[] array, int left, int right, int k) {
        Metrics.get().enterRecursion();

        if (left == right) {
            Metrics.get().exitRecursion();
            return array[left];
        }

        // For small arrays, use direct approach
        if (right - left < 10) {
            int[] small = Arrays.copyOfRange(array, left, right + 1);
            Arrays.sort(small);
            Metrics.get().exitRecursion();
            return small[k - left];
        }

        int pivotValue = getMedianOfMedians(array, left, right);
        int pivotIndex = partition(array, left, right, pivotValue);

        if (k == pivotIndex) {
            Metrics.get().exitRecursion();
            return array[k];
        } else if (k < pivotIndex) {
            int result = selectRecursive(array, left, pivotIndex - 1, k);
            Metrics.get().exitRecursion();
            return result;
        } else {
            int result = selectRecursive(array, pivotIndex + 1, right, k);
            Metrics.get().exitRecursion();
            return result;
        }
    }

    private static int getMedianOfMedians(int[] array, int left, int right) {
        int n = right - left + 1;
        int numGroups = (n + 4) / 5;
        int[] medians = new int[numGroups];

        for (int i = 0; i < numGroups; i++) {
            int groupLeft = left + i * 5;
            int groupRight = Math.min(groupLeft + 4, right);
            medians[i] = getMedianOfFive(array, groupLeft, groupRight);
        }

        // Recursive call for median of medians
        if (medians.length <= 5) {
            Arrays.sort(medians);
            return medians[medians.length / 2];
        } else {
            return getMedianOfMedians(medians, 0, medians.length - 1);
        }
    }

    private static int getMedianOfFive(int[] array, int left, int right) {
        int size = right - left + 1;
        int[] temp = new int[size];
        System.arraycopy(array, left, temp, 0, size);
        Arrays.sort(temp);
        return temp[size / 2];
    }

    private static int partition(int[] array, int left, int right, int pivotValue) {
        // Find pivot index
        int pivotIndex = left;
        for (int i = left; i <= right; i++) {
            if (array[i] == pivotValue) {
                pivotIndex = i;
                break;
            }
        }

        ArrayUtils.swap(array, pivotIndex, right);

        int storeIndex = left;
        for (int i = left; i < right; i++) {
            Metrics.get().recordComparison();
            if (array[i] <= pivotValue) {
                ArrayUtils.swap(array, storeIndex, i);
                storeIndex++;
            }
        }

        ArrayUtils.swap(array, storeIndex, right);
        return storeIndex;
    }
}