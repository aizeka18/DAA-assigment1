# Divide and Conquer Algorithms

A comprehensive implementation of classic divide-and-conquer algorithms with performance analysis, recurrence solving, and automated plotting.

## 🎯 Features

- **Four Core Algorithms**: MergeSort, QuickSort, Deterministic Select, Closest Pair
- **Performance Metrics**: Time, comparisons, recursion depth, allocations
- **Automated Plotting**: Java-based visualization without external dependencies
- **Theoretical Analysis**: Master Theorem and Akra-Bazzi method applications
- **Robust Testing**: Comprehensive edge case coverage
- **CI/CD Ready**: GitHub Actions integration

## 📊 Algorithms & Complexities

| Algorithm | Time Complexity | Space Complexity | Recurrence | Master Theorem Case |
|-----------|----------------|------------------|------------|---------------------|
| MergeSort | Θ(n log n) | Θ(n) | T(n) = 2T(n/2) + O(n) | Case 2 |
| QuickSort | Θ(n log n) avg | Θ(log n) | T(n) = T(k) + T(n-k) + O(n) | Akra-Bazzi |
| Select | Θ(n) worst | Θ(log n) | T(n) = T(n/5) + T(7n/10) + O(n) | Akra-Bazzi |
| Closest Pair | Θ(n log n) | Θ(n) | T(n) = 2T(n/2) + O(n) | Case 2 |

## 🚀 Quick Startmvn clean install


```bash
# Clone and build
git clone <repository>
cd divide-conquer-algorithms

# Run tests
mvn test

# Generate performance plots
mvn clean package

# Run specific algorithm
java -cp target/divide-conquer-1.0-SNAPSHOT.jar cli.BenchmarkRunner QUICK_SORT 5000 results.csv