package cli;

import algorithms.*;
import metrics.Metrics;
import metrics.CSVWriter;
import java.util.*;

public class BenchmarkRunner {

    public enum Algorithm {
        MERGE_SORT, QUICK_SORT, DETERMINISTIC_SELECT, CLOSEST_PAIR
    }

    public static void main(String[] args) {
        if (args.length < 2) {
            printUsage();
            return;
        }

        Algorithm algorithm = Algorithm.valueOf(args[0].toUpperCase());
        int size = Integer.parseInt(args[1]);
        String outputFile = args.length > 2 ? args[2] : "results.csv";

        try {
            runBenchmark(algorithm, size, outputFile);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void runBenchmark(Algorithm algorithm, int size, String outputFile) throws Exception {
        Random random = new Random(42);
        CSVWriter csvWriter = new CSVWriter(
                "Algorithm", "Size", "Time(ns)", "Comparisons",
                "MaxRecursionDepth", "Allocations"
        );

        System.out.printf("Running %s with size %d...\n", algorithm, size);

        for (int trial = 0; trial < 5; trial++) {
            Metrics.reset();

            switch (algorithm) {
                case MERGE_SORT:
                    runMergeSortBenchmark(random, size);
                    break;
                case QUICK_SORT:
                    runQuickSortBenchmark(random, size);
                    break;
                case DETERMINISTIC_SELECT:
                    runSelectBenchmark(random, size);
                    break;
                case CLOSEST_PAIR:
                    runClosestPairBenchmark(random, size);
                    break;
            }

            csvWriter.addRow(
                    algorithm,
                    size,
                    Metrics.get().getElapsedTime(),
                    Metrics.get().getComparisons(),
                    Metrics.get().getMaxRecursionDepth(),
                    Metrics.get().getAllocations()
            );

            System.out.printf("Trial %d: %d ns, %d comparisons, depth %d\n",
                    trial + 1,
                    Metrics.get().getElapsedTime(),
                    Metrics.get().getComparisons(),
                    Metrics.get().getMaxRecursionDepth()
            );
        }

        csvWriter.writeToFile(outputFile);
        System.out.println("Results written to " + outputFile);
    }

    private static void runMergeSortBenchmark(Random random, int size) {
        int[] array = generateRandomArray(random, size);
        MergeSort.sort(array);
    }

    private static void runQuickSortBenchmark(Random random, int size) {
        int[] array = generateRandomArray(random, size);
        QuickSort.sort(array);
    }

    private static void runSelectBenchmark(Random random, int size) {
        int[] array = generateRandomArray(random, size);
        int k = random.nextInt(size);
        DeterministicSelect.select(array, k);
    }

    private static void runClosestPairBenchmark(Random random, int size) {
        ClosestPair.Point[] points = generateRandomPoints(random, size, 1000, 1000);
        ClosestPair.findClosestDistance(points);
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

    private static void printUsage() {
        System.out.println("Usage: java cli.BenchmarkRunner <algorithm> <size> [output.csv]");
        System.out.println("Algorithms: MERGE_SORT, QUICK_SORT, DETERMINISTIC_SELECT, CLOSEST_PAIR");
        System.out.println("Example: java cli.BenchmarkRunner MERGE_SORT 1000 results.csv");
    }
}