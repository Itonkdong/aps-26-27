package mk.ukim.finki.aud.aud8.ex1.starters;

import mk.ukim.finki.dataStructures.heap.Heap;
import java.util.Arrays;

public class Main
{
    public static void main(String[] args)
    {
        runCase(1, new Integer[]{4, 10, 3, 5, 1}, new Integer[]{1, 3, 4, 5, 10});
        runCase(2, new Integer[]{}, new Integer[]{});
        runCase(3, new Integer[]{7}, new Integer[]{7});
        runCase(4, new Integer[]{5, 1, 5, 3, 1}, new Integer[]{1, 1, 3, 5, 5});
        runCase(5, new Integer[]{9, 3, 0, -2, -7}, new Integer[]{-7, -2, 0, 3, 9});
    }

    private static void runCase(int number, Integer[] values, Integer[] expected)
    {
        System.out.printf("Case %d: %s%n", number, Arrays.toString(values));
        Heap<Integer> heap = new Heap<>(values.length);
        for (int i = 0; i < values.length; i++) { heap.setElement(i, values[i]); }
        try
        {
            new HeapSorter<Integer>().heapSort(heap, values.length);
            Integer[] actual = new Integer[values.length];
            for (int i = 0; i < actual.length; i++) { actual[i] = heap.getAt(i); }
            System.out.printf("  Expected: %s | Actual: %s | %s%n", Arrays.toString(expected),
                    Arrays.toString(actual), Arrays.equals(expected, actual) ? "PASS" : "FAIL");
        }
        catch (RuntimeException error)
        {
            System.out.println("  FAIL: " + error);
        }
    }
}
