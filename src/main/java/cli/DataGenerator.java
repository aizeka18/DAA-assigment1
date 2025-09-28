package cli;

import algorithms.*;
import metrics.Metrics;
import metrics.CSVWriter;
import java.util.*;

public class DataGenerator {

    public static void main(String[] args) {
        String outputFile = args.length > 0 ? args[0] : "performance_data.csv";

        try {
            System.out.println("Generating performance data...");
            generatePerformanceData(outputFile);
            System.out.println("Data generated: " + outputFile);
        } catch (Exception e) {
            System.err.println("Error generating data: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void generatePerformanceData(String outputFile) throws Exception {
        CSVWriter csvWriter = new CSVWriter(
                "Algorithm", "Size", "Time(ns)", "Comparisons",
                "MaxRecursionDepth", "Allocations", "Trial"
        );

        int[] sizes = {100, 500, 1000, 2000, 5000, 10000};
        Random random = new Random(42);

        for (int size : sizes) {
            System.out.println("Testing size: " + size);

            // Test each algorithm 3 times for averaging
            for (int trial = 1; trial <= 3; trial++) {
                // MergeSort
                testAlgorithm("MergeSort", size, random, trial, csvWriter,
                        (arr) -> MergeSort.sort(arr));

                // QuickSort
                testAlgorithm("QuickSort", size, random, trial, csvWriter,
                        (arr) -> QuickSort.sort(arr));

                // Deterministic Select (median)
                testAlgorithm("DeterministicSelect", size, random, trial, csvWriter,
                        (arr) -> DeterministicSelect.select(arr, arr.length / 2));

                // Closest Pair (only for smaller sizes due to O(n^2) validation)
                if (size <= 2000) {
                    testClosestPair(size, random, trial, csvWriter);
                }
            }
        }

        csvWriter.writeToFile(outputFile);
    }

    private static void testAlgorithm(String name, int size, Random random, int trial,
                                      CSVWriter csvWriter, AlgorithmTest test) {
        int[] array = generateRandomArray(random, size);
        Metrics.reset();

        long startTime = System.nanoTime();
        test.run(array.clone());
        long endTime = System.nanoTime();

        csvWriter.addRow(
                name,
                size,
                endTime - startTime,
                Metrics.get().getComparisons(),
                Metrics.get().getMaxRecursionDepth(),
                Metrics.get().getAllocations(),
                trial
        );
    }

    private static void testClosestPair(int size, Random random, int trial, CSVWriter csvWriter) {
        ClosestPair.Point[] points = generateRandomPoints(random, size, 1000, 1000);
        Metrics.reset();

        long startTime = System.nanoTime();
        ClosestPair.findClosestDistance(points);
        long endTime = System.nanoTime();

        csvWriter.addRow(
                "ClosestPair",
                size,
                endTime - startTime,
                Metrics.get().getComparisons(),
                Metrics.get().getMaxRecursionDepth(),
                Metrics.get().getAllocations(),
                trial
        );
    }

    private static int[] generateRandomArray(Random random, int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(10000);
        }
        return array;
    }

    private static ClosestPair.Point[] generateRandomPoints(Random random, int count, double maxX, double maxY) {
        ClosestPair.Point[] points = new ClosestPair.Point[count];
        for (int i = 0; i < count; i++) {
            points[i] = new ClosestPair.Point(
                    random.nextDouble() * maxX,
                    random.nextDouble() * maxY
            );
        }
        return points;
    }

    @FunctionalInterface
    interface AlgorithmTest {
        void run(int[] array);
    }
}