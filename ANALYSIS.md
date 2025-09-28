# Algorithm Analysis Report

## Recurrence Analysis

### MergeSort
**Recurrence:** T(n) = 2T(n/2) + O(n)  
**Method:** Master Theorem Case 2  
**Θ-result:** Θ(n log n)

### QuickSort
**Recurrence:** T(n) = T(k) + T(n-k-1) + O(n)  
**Method:** Akra-Bazzi intuition  
**Θ-result:** Θ(n log n) average case

### Deterministic Select
**Recurrence:** T(n) ≤ T(⌈n/5⌉) + T(⌊7n/10⌋ + 6) + O(n)  
**Method:** Akra-Bazzi  
**Θ-result:** Θ(n)

### Closest Pair
**Recurrence:** T(n) = 2T(n/2) + O(n)  
**Method:** Master Theorem Case 2  
**Θ-result:** Θ(n log n)

## Generating Performance Plots

Use Maven to generate performance data and plots:

```bash
# Generate performance data and plots
mvn clean package

# Or run individually:
mvn exec:java@generate-data
mvn exec:java@generate-plots