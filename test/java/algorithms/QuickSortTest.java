package algorithms;

import metrics.Metrics;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.Random;

class QuickSortTest {
    private final Random random = new Random(42);

    @Test
    void testEmptyArray() {
        int[] array = {};
        QuickSort.sort(array);
        assertArrayEquals(new int[]{}, array);
    }

    @Test
    void testSingleElement() {
        int[] array = {5};
        QuickSort.sort(array);
        assertArrayEquals(new int[]{5}, array);
    }

    @Test
    void testRandomArray() {
        int[] array = generateRandomArray(1000);
        int[] expected = array.clone();

        QuickSort.sort(array);
        Arrays.sort(expected);

        assertArrayEquals(expected, array);
    }

    @Test
    void testRecursionDepthBounded() {
        int[] array = generateRandomArray(10000);
        QuickSort.sort(array);

        int maxDepth = Metrics.get().getMaxRecursionDepth();
        int expectedMaxDepth = 2 * (int) (Math.log(array.length) / Math.log(2)) + 10;

        assertTrue(maxDepth <= expectedMaxDepth,
                "Recursion depth should be bounded by O(log n). Actual: " + maxDepth);
    }

    private int[] generateRandomArray(int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(10000);
        }
        return array;
    }
}