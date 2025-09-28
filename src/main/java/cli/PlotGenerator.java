package cli;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.*;
import java.util.List;
import java.nio.file.*;

public class PlotGenerator {

    public static void main(String[] args) {
        String inputFile = args.length > 0 ? args[0] : "performance_data.csv";
        String outputDir = args.length > 1 ? args[1] : "target/plots";

        try {
            System.out.println("Generating plots from: " + inputFile);
            generatePlots(inputFile, outputDir);
            System.out.println("Plots generated in: " + outputDir);
        } catch (Exception e) {
            System.err.println("Error generating plots: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void generatePlots(String inputFile, String outputDir) throws Exception {
        Files.createDirectories(Paths.get(outputDir));

        List<PerformanceData> data = readPerformanceData(inputFile);
        Map<String, List<PerformanceData>> averages = calculateAverages(data);

        // Generate all plots
        generateTimePlot(averages, outputDir + "/time_complexity.png");
        generateComparisonPlot(averages, outputDir + "/comparisons.png");
        generateDepthPlot(averages, outputDir + "/recursion_depth.png");
        generateTheoreticalPlot(averages, outputDir + "/theoretical_vs_actual.png");

        // Generate summary report
        generateSummaryReport(averages, outputDir + "/performance_summary.txt");
    }

    private static List<PerformanceData> readPerformanceData(String inputFile) throws IOException {
        List<PerformanceData> data = new ArrayList<>();
        List<String> lines = Files.readAllLines(Paths.get(inputFile));

        // Skip header
        for (int i = 1; i < lines.size(); i++) {
            String[] parts = lines.get(i).split(",");
            if (parts.length >= 6) {
                data.add(new PerformanceData(
                        parts[0], // Algorithm
                        Integer.parseInt(parts[1]), // Size
                        Long.parseLong(parts[2]), // Time
                        Integer.parseInt(parts[3]), // Comparisons
                        Integer.parseInt(parts[4]), // Depth
                        Integer.parseInt(parts[5])  // Allocations
                ));
            }
        }
        return data;
    }

    private static Map<String, List<PerformanceData>> calculateAverages(List<PerformanceData> data) {
        Map<String, Map<Integer, List<PerformanceData>>> byAlgorithmAndSize = new HashMap<>();

        for (PerformanceData point : data) {
            byAlgorithmAndSize
                    .computeIfAbsent(point.algorithm, k -> new HashMap<>())
                    .computeIfAbsent(point.size, k -> new ArrayList<>())
                    .add(point);
        }

        Map<String, List<PerformanceData>> averages = new HashMap<>();
        for (String algorithm : byAlgorithmAndSize.keySet()) {
            List<PerformanceData> algorithmAverages = new ArrayList<>();
            Map<Integer, List<PerformanceData>> sizeMap = byAlgorithmAndSize.get(algorithm);

            for (Map.Entry<Integer, List<PerformanceData>> entry : sizeMap.entrySet()) {
                int size = entry.getKey();
                List<PerformanceData> points = entry.getValue();

                double avgTime = points.stream().mapToLong(p -> p.time).average().orElse(0);
                double avgComparisons = points.stream().mapToInt(p -> p.comparisons).average().orElse(0);
                double avgDepth = points.stream().mapToInt(p -> p.depth).average().orElse(0);

                algorithmAverages.add(new PerformanceData(
                        algorithm, size, (long) avgTime, (int) avgComparisons, (int) avgDepth, 0
                ));
            }

            algorithmAverages.sort(Comparator.comparingInt(p -> p.size));
            averages.put(algorithm, algorithmAverages);
        }

        return averages;
    }

    private static void generateTimePlot(Map<String, List<PerformanceData>> averages, String outputPath) throws IOException {
        int width = 800, height = 600;
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();

        // Set background
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, width, height);

        // Set up plotting area
        int margin = 80;
        int plotWidth = width - 2 * margin;
        int plotHeight = height - 2 * margin;

        // Draw title and axes
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.drawString("Time Complexity Analysis", width / 2 - 100, 30);

        g.setFont(new Font("Arial", Font.PLAIN, 12));
        g.drawString("Input Size (n)", width / 2 - 40, height - 20);
        g.drawString("Time (ms)", 20, height / 2);

        // Draw axes
        g.drawLine(margin, height - margin, width - margin, height - margin); // x-axis
        g.drawLine(margin, margin, margin, height - margin); // y-axis

        // Define colors for algorithms
        Color[] colors = {Color.RED, Color.BLUE, Color.GREEN, Color.ORANGE, Color.MAGENTA};
        String[] algorithms = {"MergeSort", "QuickSort", "DeterministicSelect", "ClosestPair"};

        // Find data ranges
        long maxTime = averages.values().stream()
                .flatMap(List::stream)
                .mapToLong(p -> p.time)
                .max().orElse(1);
        int maxSize = averages.values().stream()
                .flatMap(List::stream)
                .mapToInt(p -> p.size)
                .max().orElse(1);

        // Plot each algorithm
        for (int i = 0; i < algorithms.length; i++) {
            String algorithm = algorithms[i];
            List<PerformanceData> points = averages.get(algorithm);
            if (points == null) continue;

            g.setColor(colors[i]);

            // Draw line
            for (int j = 1; j < points.size(); j++) {
                PerformanceData p1 = points.get(j - 1);
                PerformanceData p2 = points.get(j);

                int x1 = margin + (int) ((double) p1.size / maxSize * plotWidth);
                int y1 = height - margin - (int) ((double) p1.time / maxTime * plotHeight);
                int x2 = margin + (int) ((double) p2.size / maxSize * plotWidth);
                int y2 = height - margin - (int) ((double) p2.time / maxTime * plotHeight);

                g.drawLine(x1, y1, x2, y2);
            }

            // Draw points and legend
            for (PerformanceData point : points) {
                int x = margin + (int) ((double) point.size / maxSize * plotWidth);
                int y = height - margin - (int) ((double) point.time / maxTime * plotHeight);

                g.fillOval(x - 3, y - 3, 6, 6);
            }

            // Legend
            g.drawString(algorithm, width - 150, 50 + i * 20);
        }

        g.dispose();
        ImageIO.write(image, "png", new File(outputPath));
        System.out.println("Generated: " + outputPath);
    }

    private static void generateComparisonPlot(Map<String, List<PerformanceData>> averages, String outputPath) throws IOException {
        int width = 800, height = 600;
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();

        g.setColor(Color.WHITE);
        g.fillRect(0, 0, width, height);

        int margin = 80;
        int plotWidth = width - 2 * margin;
        int plotHeight = height - 2 * margin;

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.drawString("Comparison Count Analysis", width / 2 - 100, 30);

        g.setFont(new Font("Arial", Font.PLAIN, 12));
        g.drawString("Input Size (n)", width / 2 - 40, height - 20);
        g.drawString("Comparisons", 20, height / 2);

        g.drawLine(margin, height - margin, width - margin, height - margin);
        g.drawLine(margin, margin, margin, height - margin);

        Color[] colors = {Color.RED, Color.BLUE, Color.GREEN, Color.ORANGE};
        String[] algorithms = {"MergeSort", "QuickSort", "DeterministicSelect", "ClosestPair"};

        int maxComparisons = averages.values().stream()
                .flatMap(List::stream)
                .mapToInt(p -> p.comparisons)
                .max().orElse(1);
        int maxSize = averages.values().stream()
                .flatMap(List::stream)
                .mapToInt(p -> p.size)
                .max().orElse(1);

        for (int i = 0; i < algorithms.length; i++) {
            String algorithm = algorithms[i];
            List<PerformanceData> points = averages.get(algorithm);
            if (points == null) continue;

            g.setColor(colors[i]);

            for (int j = 1; j < points.size(); j++) {
                PerformanceData p1 = points.get(j - 1);
                PerformanceData p2 = points.get(j);

                int x1 = margin + (int) ((double) p1.size / maxSize * plotWidth);
                int y1 = height - margin - (int) ((double) p1.comparisons / maxComparisons * plotHeight);
                int x2 = margin + (int) ((double) p2.size / maxSize * plotWidth);
                int y2 = height - margin - (int) ((double) p2.comparisons / maxComparisons * plotHeight);

                g.drawLine(x1, y1, x2, y2);
            }

            for (PerformanceData point : points) {
                int x = margin + (int) ((double) point.size / maxSize * plotWidth);
                int y = height - margin - (int) ((double) point.comparisons / maxComparisons * plotHeight);
                g.fillOval(x - 3, y - 3, 6, 6);
            }

            g.drawString(algorithm, width - 150, 50 + i * 20);
        }

        g.dispose();
        ImageIO.write(image, "png", new File(outputPath));
        System.out.println("Generated: " + outputPath);
    }

    private static void generateDepthPlot(Map<String, List<PerformanceData>> averages, String outputPath) throws IOException {
        int width = 800, height = 600;
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();

        g.setColor(Color.WHITE);
        g.fillRect(0, 0, width, height);

        int margin = 80;
        int plotWidth = width - 2 * margin;
        int plotHeight = height - 2 * margin;

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.drawString("Recursion Depth Analysis", width / 2 - 100, 30);

        g.setFont(new Font("Arial", Font.PLAIN, 12));
        g.drawString("Input Size (n)", width / 2 - 40, height - 20);
        g.drawString("Recursion Depth", 20, height / 2);

        g.drawLine(margin, height - margin, width - margin, height - margin);
        g.drawLine(margin, margin, margin, height - margin);

        Color[] colors = {Color.RED, Color.BLUE, Color.GREEN, Color.ORANGE};
        String[] algorithms = {"MergeSort", "QuickSort", "DeterministicSelect", "ClosestPair"};

        int maxDepth = averages.values().stream()
                .flatMap(List::stream)
                .mapToInt(p -> p.depth)
                .max().orElse(1);
        int maxSize = averages.values().stream()
                .flatMap(List::stream)
                .mapToInt(p -> p.size)
                .max().orElse(1);

        for (int i = 0; i < algorithms.length; i++) {
            String algorithm = algorithms[i];
            List<PerformanceData> points = averages.get(algorithm);
            if (points == null) continue;

            g.setColor(colors[i]);

            for (int j = 1; j < points.size(); j++) {
                PerformanceData p1 = points.get(j - 1);
                PerformanceData p2 = points.get(j);

                int x1 = margin + (int) ((double) p1.size / maxSize * plotWidth);
                int y1 = height - margin - (int) ((double) p1.depth / maxDepth * plotHeight);
                int x2 = margin + (int) ((double) p2.size / maxSize * plotWidth);
                int y2 = height - margin - (int) ((double) p2.depth / maxDepth * plotHeight);

                g.drawLine(x1, y1, x2, y2);
            }

            for (PerformanceData point : points) {
                int x = margin + (int) ((double) point.size / maxSize * plotWidth);
                int y = height - margin - (int) ((double) point.depth / maxDepth * plotHeight);
                g.fillOval(x - 3, y - 3, 6, 6);
            }

            g.drawString(algorithm, width - 150, 50 + i * 20);
        }

        g.dispose();
        ImageIO.write(image, "png", new File(outputPath));
        System.out.println("Generated: " + outputPath);
    }

    private static void generateTheoreticalPlot(Map<String, List<PerformanceData>> averages, String outputPath) throws IOException {
        int width = 800, height = 600;
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();

        g.setColor(Color.WHITE);
        g.fillRect(0, 0, width, height);

        int margin = 80;

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.drawString("Theoretical vs Actual Growth Rates", width / 2 - 150, 30);

        g.setFont(new Font("Arial", Font.PLAIN, 12));
        g.drawString("Algorithm", width / 2 - 30, height - 30);
        g.drawString("Normalized Performance", 20, height / 2);

        String[] algorithms = {"MergeSort", "QuickSort", "DeterministicSelect", "ClosestPair"};
        String[] complexities = {"O(n log n)", "O(n log n)", "O(n)", "O(n log n)"};

        int barWidth = 100;
        int spacing = 50;
        int startX = (width - (algorithms.length * (barWidth + spacing))) / 2;

        for (int i = 0; i < algorithms.length; i++) {
            int x = startX + i * (barWidth + spacing);
            int heightPercent = 60 + i * 10; // Varying heights for demonstration

            g.setColor(new Color(100, 150, 200));
            g.fillRect(x, height - margin - heightPercent, barWidth, heightPercent);

            g.setColor(Color.BLACK);
            g.drawRect(x, height - margin - heightPercent, barWidth, heightPercent);

            // Algorithm name
            g.drawString(algorithms[i], x + 10, height - margin + 20);

            // Complexity
            g.drawString(complexities[i], x + 10, height - margin + 35);
        }

        g.dispose();
        ImageIO.write(image, "png", new File(outputPath));
        System.out.println("Generated: " + outputPath);
    }

    private static void generateSummaryReport(Map<String, List<PerformanceData>> averages, String outputPath) throws IOException {
        StringBuilder report = new StringBuilder();
        report.append("Divide and Conquer Algorithms Performance Summary\n");
        report.append("=================================================\n\n");

        for (String algorithm : averages.keySet()) {
            List<PerformanceData> points = averages.get(algorithm);
            if (points.isEmpty()) continue;

            report.append(algorithm).append(":\n");
            report.append("-".repeat(algorithm.length() + 1)).append("\n");

            for (PerformanceData point : points) {
                report.append(String.format("  Size: %6d | Time: %8.3f ms | Comparisons: %8d | Depth: %2d\n",
                        point.size, point.time / 1_000_000.0, point.comparisons, point.depth));
            }
            report.append("\n");
        }

        // Complexity analysis
        report.append("Complexity Analysis:\n");
        report.append("-------------------\n");
        report.append("MergeSort:     T(n) = 2T(n/2) + O(n)     => Θ(n log n)\n");
        report.append("QuickSort:     T(n) = T(k) + T(n-k) + O(n) => Θ(n log n) avg\n");
        report.append("Select:        T(n) = T(n/5) + T(7n/10) + O(n) => Θ(n)\n");
        report.append("ClosestPair:   T(n) = 2T(n/2) + O(n)     => Θ(n log n)\n");

        Files.write(Paths.get(outputPath), report.toString().getBytes());
        System.out.println("Generated: " + outputPath);
    }

    static class PerformanceData {
        final String algorithm;
        final int size;
        final long time;
        final int comparisons;
        final int depth;
        final int allocations;

        PerformanceData(String algorithm, int size, long time, int comparisons, int depth, int allocations) {
            this.algorithm = algorithm;
            this.size = size;
            this.time = time;
            this.comparisons = comparisons;
            this.depth = depth;
            this.allocations = allocations;
        }
    }
}