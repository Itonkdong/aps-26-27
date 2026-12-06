package mk.ukim.finki.dataStructures.heap.tester;

import mk.ukim.finki.dataStructures.heap.Heap;

import java.util.Arrays;

/**
 * Demonstrates the supplied heap operations without implementing heap sort.
 */
public class HeapTester
{
    public static void main(String[] args)
    {
        runCase(1, new Integer[]{4, 10, 3, 5, 1});
        runCase(2, new Integer[]{});
        runCase(3, new Integer[]{7});
        runCase(4, new Integer[]{5, 5, 2, 9, 9});
        runCase(5, new Integer[]{-3, -1, -5, 0, 2});
    }

    private static void runCase(int number, Integer[] values)
    {
        Heap<Integer> heap = new Heap<>(values.length);
        for (int i = 0; i < values.length; i++)
        {
            heap.setElement(i, values[i]);
        }
        heap.buildHeap();

        Integer[] actual = new Integer[values.length];

        boolean valid = true;
        for (int i = 0; i < values.length; i++)
        {
            actual[i] = heap.getAt(i);
            int left = heap.getLeft(i), right = heap.getRight(i);
            if (left < values.length)
            {
                valid &= heap.getAt(i) >= heap.getAt(left);
            }
            if (right < values.length)
            {
                valid &= heap.getAt(i) >= heap.getAt(right);
            }
        }
        Integer[] sortedInput = values.clone(), sortedOutput = actual.clone();
        Arrays.sort(sortedInput);
        Arrays.sort(sortedOutput);
        valid &= Arrays.equals(sortedInput, sortedOutput);
        System.out.printf("Case %d: %s -> %s | %s%n", number,
                Arrays.toString(values), Arrays.toString(actual), valid ? "PASS" : "FAIL");
        if (!valid)
        {
            throw new AssertionError("Heap construction failed");
        }
    }
}
