package algorithms;

import metrics.Metrics;
import java.util.*;

public class ClosestPair {

    public static class Point implements Comparable<Point> {
        public final double x, y;

        public Point(double x, double y) {
            this.x = x;
            this.y = y;
        }

        public double distanceTo(Point other) {
            double dx = x - other.x;
            double dy = y - other.y;
            return Math.sqrt(dx * dx + dy * dy);
        }

        @Override
        public int compareTo(Point other) {
            return Double.compare(this.x, other.x);
        }

        @Override
        public String toString() {
            return String.format("(%.2f, %.2f)", x, y);
        }
    }

    public static double findClosestDistance(Point[] points) {
        Metrics.reset();
        Metrics.get().startTimer();

        if (points == null || points.length < 2) {
            throw new IllegalArgumentException("At least two points required");
        }

        Point[] pointsByX = Arrays.copyOf(points, points.length);
        Arrays.sort(pointsByX);

        Point[] pointsByY = Arrays.copyOf(points, points.length);
        Arrays.sort(pointsByY, (a, b) -> Double.compare(a.y, b.y));

        double result = findClosestDistance(pointsByX, pointsByY, 0, points.length - 1);

        Metrics.get().stopTimer();
        return result;
    }

    private static double findClosestDistance(Point[] pointsByX, Point[] pointsByY, int left, int right) {
        Metrics.get().enterRecursion();

        int n = right - left + 1;

        if (n <= 3) {
            double minDistance = bruteForce(pointsByX, left, right);
            Metrics.get().exitRecursion();
            return minDistance;
        }

        int mid = left + (right - left) / 2;
        Point midPoint = pointsByX[mid];

        List<Point> leftPointsY = new ArrayList<>();
        List<Point> rightPointsY = new ArrayList<>();

        for (int i = 0; i < pointsByY.length; i++) {
            if (pointsByY[i].x <= midPoint.x) {
                leftPointsY.add(pointsByY[i]);
            } else {
                rightPointsY.add(pointsByY[i]);
            }
        }

        Point[] leftY = leftPointsY.toArray(new Point[0]);
        Point[] rightY = rightPointsY.toArray(new Point[0]);

        double leftMin = findClosestDistance(pointsByX, leftY, left, mid);
        double rightMin = findClosestDistance(pointsByX, rightY, mid + 1, right);

        double minDistance = Math.min(leftMin, rightMin);

        minDistance = checkStrip(pointsByY, midPoint, minDistance);

        Metrics.get().exitRecursion();
        return minDistance;
    }

    private static double bruteForce(Point[] points, int left, int right) {
        double minDistance = Double.MAX_VALUE;

        for (int i = left; i <= right; i++) {
            for (int j = i + 1; j <= right; j++) {
                double distance = points[i].distanceTo(points[j]);
                Metrics.get().recordComparison();
                if (distance < minDistance) {
                    minDistance = distance;
                }
            }
        }

        return minDistance;
    }

    private static double checkStrip(Point[] pointsByY, Point midPoint, double minDistance) {
        List<Point> strip = new ArrayList<>();

        for (Point point : pointsByY) {
            if (Math.abs(point.x - midPoint.x) < minDistance) {
                strip.add(point);
            }
        }

        for (int i = 0; i < strip.size(); i++) {
            for (int j = i + 1; j < strip.size() && (strip.get(j).y - strip.get(i).y) < minDistance; j++) {
                if (j - i > 7) {
                    break;
                }
                double distance = strip.get(i).distanceTo(strip.get(j));
                Metrics.get().recordComparison();
                if (distance < minDistance) {
                    minDistance = distance;
                }
            }
        }

        return minDistance;
    }

    public static double bruteForceClosestDistance(Point[] points) {
        if (points == null || points.length < 2) {
            throw new IllegalArgumentException("At least two points required");
        }

        double minDistance = Double.MAX_VALUE;
        for (int i = 0; i < points.length; i++) {
            for (int j = i + 1; j < points.length; j++) {
                double distance = points[i].distanceTo(points[j]);
                if (distance < minDistance) {
                    minDistance = distance;
                }
            }
        }
        return minDistance;
    }
}