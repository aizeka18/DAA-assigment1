package util;

import java.util.Random;

public class ArrayUtils {
    private static final Random RANDOM = new Random();

    public static void shuffle(int[] array) {
        for (int i = array.length - 1; i > 0; i--) {
            int j = RANDOM.nextInt(i + 1);
            swap(array, i, j);
        }
    }

    public static void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    public static boolean isSorted(int[] array) {
        for (int i = 1; i < array.length; i++) {
            if (array[i] < array[i - 1]) {
                return false;
            }
        }
        return true;
    }

    public static void validateRange(int[] array, int left, int right) {
        if (array == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }
        if (left < 0 || left >= array.length) {
            throw new IllegalArgumentException("Left index out of bounds: " + left);
        }
        if (right < 0 || right >= array.length) {
            throw new IllegalArgumentException("Right index out of bounds: " + right);
        }
        if (left > right) {
            throw new IllegalArgumentException("Left index greater than right: " + left + " > " + right);
        }
    }

    public static int medianOfThree(int[] array, int left, int right) {
        int mid = left + (right - left) / 2;

        if (array[left] > array[mid]) {
            swap(array, left, mid);
        }
        if (array[left] > array[right]) {
            swap(array, left, right);
        }
        if (array[mid] > array[right]) {
            swap(array, mid, right);
        }

        return mid;
    }
}