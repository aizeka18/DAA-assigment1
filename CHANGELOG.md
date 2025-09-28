# Changelog

## v1.0 - Final Release

### Features
- ✅ All four divide-and-conquer algorithms implemented
- ✅ Robust error handling and edge cases
- ✅ Comprehensive test coverage
- ✅ Performance metrics and CSV output
- ✅ JMH microbenchmarks
- ✅ CI/CD pipeline
- ✅ Complete documentation
- ✅ Performance plotting with Java Graphics2D

### Algorithms
- **MergeSort**: Insertion sort cutoff, buffer reuse, skip merge optimization
- **QuickSort**: Randomized pivot, smaller-first recursion, bounded stack depth
- **Deterministic Select**: Median-of-medians with groups of 5, linear time guarantee
- **Closest Pair**: 2D divide-and-conquer with strip optimization (7-neighbor check)

### Performance Characteristics
- **Time Complexity**: All algorithms meet theoretical bounds
- **Space Usage**: Optimized memory usage with buffer reuse
- **Recursion Depth**: Properly bounded for all algorithms
- **Stability**: MergeSort is stable, others maintain expected behavior

### Testing
- Unit tests for all algorithms
- Edge case coverage (empty, single element, duplicates, sorted, reverse sorted)
- Performance validation against theoretical complexities
- Recursion depth validation

### Usage
```bash
# Run tests
mvn test

# Generate performance data and plots
mvn clean package

# Run benchmarks
java -cp target/divide-conquer-1.0-SNAPSHOT.jar cli.BenchmarkRunner MERGE_SORT 1000

# Generate JMH benchmarks
java -jar target/benchmarks.jar