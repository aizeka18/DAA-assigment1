package algorithms;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EdgeCaseTest {

    @Test
    void testAllDuplicates() {
        int[] array = {5, 5, 5, 5, 5};
        int[] expected = array.clone();

        MergeSort.sort(array);
        assertArrayEquals(expected, array);

        QuickSort.sort(array);
        assertArrayEquals(expected, array);
    }

    @Test
    void testTinyArrays() {
        for (int size = 0; size <= 3; size++) {
            int[] array = generateArray(size);
            int[] expected = array.clone();
            java.util.Arrays.sort(expected);

            MergeSort.sort(array);
            assertArrayEquals(expected, array, "MergeSort failed for size " + size);

            array = generateArray(size);
            QuickSort.sort(array);
            assertArrayEquals(expected, array, "QuickSort failed for size " + size);
        }
    }

    @Test
    void testAlreadySortedWithDuplicates() {
        int[] array = {1, 2, 2, 3, 3, 3, 4, 5};
        int[] expected = array.clone();

        MergeSort.sort(array);
        assertArrayEquals(expected, array);

        QuickSort.sort(array);
        assertArrayEquals(expected, array);
    }

    @Test
    void testSelectWithDuplicates() {
        int[] array = {3, 1, 4, 1, 5, 9, 2, 6, 5, 3};

        for (int k = 0; k < array.length; k++) {
            int[] copy = array.clone();
            int result = DeterministicSelect.select(copy, k);
            java.util.Arrays.sort(copy);
            assertEquals(copy[k], result, "Failed for k=" + k);
        }
    }

    @Test
    void testClosestPairDuplicatePoints() {
        ClosestPair.Point[] points = {
                new ClosestPair.Point(1, 1),
                new ClosestPair.Point(1, 1),
                new ClosestPair.Point(2, 2)
        };
        double distance = ClosestPair.findClosestDistance(points);
        assertEquals(0.0, distance, 1e-9);
    }

    @Test
    void testClosestPairCollinearPoints() {
        ClosestPair.Point[] points = {
                new ClosestPair.Point(0, 0),
                new ClosestPair.Point(1, 1),
                new ClosestPair.Point(2, 2),
                new ClosestPair.Point(3, 3)
        };
        double distance = ClosestPair.findClosestDistance(points);
        double expected = Math.sqrt(2); // Distance between (0,0) and (1,1)
        assertEquals(expected, distance, 1e-9);
    }

    @Test
    void testSelectWithSingleElement() {
        int[] array = {42};
        int result = DeterministicSelect.select(array, 0);
        assertEquals(42, result);
    }

    @Test
    void testQuickSortWithSortedInput() {
        int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] expected = array.clone();

        QuickSort.sort(array);
        assertArrayEquals(expected, array);
    }

    @Test
    void testQuickSortWithReverseSortedInput() {
        int[] array = {10, 9, 8, 7, 6, 5, 4, 3, 2, 1};
        int[] expected = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        QuickSort.sort(array);
        assertArrayEquals(expected, array);
    }

    private int[] generateArray(int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = i;
        }
        return array;
    }
}