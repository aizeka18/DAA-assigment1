package benchmark;

import algorithms.DeterministicSelect;
import algorithms.MergeSort;
import algorithms.QuickSort;
import org.openjdk.jmh.annotations.*;
import java.util.Random;
import java.util.concurrent.TimeUnit;

@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MILLISECONDS)
@State(Scope.Thread)
@Warmup(iterations = 3, time = 1)
@Measurement(iterations = 5, time = 1)
@Fork(2)
public class SelectVsSortBenchmark {

    @Param({"1000", "10000", "100000"})
    private int size;

    private int[] array;
    private int k;
    private Random random;

    @Setup(Level.Trial)
    public void setup() {
        random = new Random(42);
        array = generateRandomArray(size);
        k = size / 2; // Select median
    }

    @Benchmark
    public int deterministicSelect() {
        return DeterministicSelect.select(array.clone(), k);
    }

    @Benchmark
    public void mergeSort() {
        MergeSort.sort(array.clone());
    }

    @Benchmark
    public void quickSort() {
        QuickSort.sort(array.clone());
    }

    @Benchmark
    public int sortThenSelect() {
        int[] copy = array.clone();
        java.util.Arrays.sort(copy);
        return copy[k];
    }

    private int[] generateRandomArray(int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(10000);
        }
        return array;
    }
}