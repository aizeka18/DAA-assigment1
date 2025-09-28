package algorithms;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.Random;

class DeterministicSelectTest {
    private final Random random = new Random(42);

    @Test
    void testSelectFirstElement() {
        int[] array = {5, 2, 8, 1, 9};
        int result = DeterministicSelect.select(array, 0);
        assertEquals(1, result);
    }

    @Test
    void testSelectLastElement() {
        int[] array = {5, 2, 8, 1, 9};
        int result = DeterministicSelect.select(array, 4);
        assertEquals(9, result);
    }

    @Test
    void testSelectMedian() {
        int[] array = {5, 2, 8, 1, 9};
        int result = DeterministicSelect.select(array, 2);
        assertEquals(5, result);
    }

    @Test
    void testSmallArray() {
        int[] array = {3, 1, 2};
        int result = DeterministicSelect.select(array, 1);
        assertEquals(2, result);
    }

    @Test
    void testSingleElement() {
        int[] array = {42};
        int result = DeterministicSelect.select(array, 0);
        assertEquals(42, result);
    }

    @Test
    void testWithDuplicates() {
        int[] array = {3, 1, 4, 1, 5, 9, 2, 6, 5, 3};

        for (int k = 0; k < array.length; k++) {
            int[] copy = array.clone();
            int result = DeterministicSelect.select(copy, k);
            Arrays.sort(copy);
            assertEquals(copy[k], result, "Failed for k=" + k);
        }
    }

    @Test
    void testRandomArraysSmall() {
        testRandomArrayOfSize(10);
        testRandomArrayOfSize(50);
        testRandomArrayOfSize(100);
    }

    private void testRandomArrayOfSize(int size) {
        int[] array = generateRandomArray(size);
        int[] sorted = array.clone();
        Arrays.sort(sorted);

        // Test first, middle, last
        int[] testIndices = {0, size/4, size/2, 3*size/4, size-1};

        for (int k : testIndices) {
            if (k < size) {
                int[] copy = array.clone();
                int result = DeterministicSelect.select(copy, k);
                assertEquals(sorted[k], result,
                        "Failed for k=" + k + " in array of size " + size);
            }
        }
    }

    @Test
    void testInvalidInput() {
        assertThrows(IllegalArgumentException.class,
                () -> DeterministicSelect.select(null, 0));
        assertThrows(IllegalArgumentException.class,
                () -> DeterministicSelect.select(new int[]{}, 0));
        assertThrows(IllegalArgumentException.class,
                () -> DeterministicSelect.select(new int[]{1, 2}, -1));
        assertThrows(IllegalArgumentException.class,
                () -> DeterministicSelect.select(new int[]{1, 2}, 2));
    }

    private int[] generateRandomArray(int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(1000);
        }
        return array;
    }
}