public class Main {

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║                 Divide & Conquer Algorithms v1.0            ║");
        System.out.println("║                 Master Theorem Implementation               ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("📊 Algorithms Implemented:");
        System.out.println("  • MergeSort (optimized with insertion sort cutoff)");
        System.out.println("  • QuickSort (randomized pivot, smaller-first recursion)");
        System.out.println("  • Deterministic Select (Median-of-Medians, O(n) guaranteed)");
        System.out.println("  • Closest Pair of Points (2D, O(n log n))");
        System.out.println();
        System.out.println("🎯 Performance Features:");
        System.out.println("  • Recursion depth tracking");
        System.out.println("  • Operation counting (comparisons, allocations)");
        System.out.println("  • Automated performance plotting");
        System.out.println("  • JMH microbenchmarks");
        System.out.println();
        System.out.println("🚀 Usage Examples:");
        System.out.println("  mvn test                            # Run all tests");
        System.out.println("  mvn clean package                   # Build + generate plots");
        System.out.println("  java -cp target/divide-conquer-1.0-SNAPSHOT.jar cli.BenchmarkRunner MERGE_SORT 1000");
        System.out.println("  java -jar target/benchmarks.jar     # Run JMH benchmarks");
        System.out.println();
        System.out.println("📈 Generated Reports:");
        System.out.println("  target/plots/time_complexity.png      - Time analysis");
        System.out.println("  target/plots/comparisons.png          - Operation counts");
        System.out.println("  target/plots/recursion_depth.png      - Recursion analysis");
        System.out.println("  target/performance_summary.txt        - Text summary");
        System.out.println();
        System.out.println("See ANALYSIS.md for detailed algorithm analysis and Master Theorem applications.");
        System.out.println("See CHANGELOG.md for version history and features.");
    }
}