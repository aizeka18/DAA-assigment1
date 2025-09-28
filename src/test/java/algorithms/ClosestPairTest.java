package algorithms;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;

class ClosestPairTest {
    private final Random random = new Random(42);

    @Test
    void testTwoPoints() {
        ClosestPair.Point[] points = {
                new ClosestPair.Point(0, 0),
                new ClosestPair.Point(3, 4)
        };
        double distance = ClosestPair.findClosestDistance(points);
        assertEquals(5.0, distance, 1e-9);
    }

    @Test
    void testThreePoints() {
        ClosestPair.Point[] points = {
                new ClosestPair.Point(0, 0),
                new ClosestPair.Point(1, 1),
                new ClosestPair.Point(3, 4)
        };
        double expected = Math.sqrt(2);
        double actual = ClosestPair.findClosestDistance(points);
        assertEquals(expected, actual, 1e-9);
    }

    @Test
    void testRandomSmallSet() {
        ClosestPair.Point[] points = generateRandomPoints(50, 100, 100);

        double expected = ClosestPair.bruteForceClosestDistance(points);
        double actual = ClosestPair.findClosestDistance(points);

        assertEquals(expected, actual, 1e-9);
    }

    @Test
    void testLargeRandomSet() {
        ClosestPair.Point[] points = generateRandomPoints(1000, 1000, 1000);

        double distance = ClosestPair.findClosestDistance(points);

        assertTrue(distance >= 0, "Distance should be non-negative");
    }

    private ClosestPair.Point[] generateRandomPoints(int count, double maxX, double maxY) {
        ClosestPair.Point[] points = new ClosestPair.Point[count];
        for (int i = 0; i < count; i++) {
            points[i] = new ClosestPair.Point(
                    random.nextDouble() * maxX,
                    random.nextDouble() * maxY
            );
        }
        return points;
    }
}