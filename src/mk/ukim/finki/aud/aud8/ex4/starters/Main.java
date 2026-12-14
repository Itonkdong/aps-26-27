package mk.ukim.finki.aud.aud8.ex4.starters;

import mk.ukim.finki.dataStructures.binarysearchtree.BinarySearchTree;
import java.util.Arrays;
import java.util.function.IntSupplier;

public class Main
{
    public static void main(String[] args)
    {
        runCase(1, new int[]{8, 2, 11, 1, 5, 19, 3, 6, 13}, 8, 6, 11);
        runCase(2, new int[]{8, 2, 11, 1, 5, 19, 3, 6, 13}, 2, 1, 3);
        runCase(3, new int[]{8, 2, 11, 1, 5, 19, 3, 6, 13}, 1, -1, 2);
        runCase(4, new int[]{8, 2, 11, 1, 5, 19, 3, 6, 13}, 19, 13, -1);
        runCase(5, new int[]{42}, 42, -1, -1);
        runCase(6, new int[]{8, 2, 11, 1, 5, 19, 3, 6, 13}, 11, 8, 13);
        runCase(7, new int[]{8, 2, 11, 1, 5, 19, 3, 6, 13}, 6, 5, 8); // Successor several levels up.
        runCase(8, new int[]{8, 2, 11, 1, 5, 19, 3, 6, 13}, 13, 11, 19); // Predecessor several levels up.
        runCase(9, new int[]{8, 2, 11, 5, 3, 4}, 5, 4, 8); // Only a left child, with a successor above.
        runCase(10, new int[]{8, 11}, 8, -1, 11); // Root is the minimum.
        runCase(11, new int[]{8, 6}, 8, 6, -1); // Root is the maximum.
        runCase(12, new int[]{0, Integer.MIN_VALUE, Integer.MAX_VALUE}, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        runCase(13, new int[]{-10, 10, 0, -2, -3, 2}, 0, -2, 2);
        runCase(14, new int[]{-10, 10, 0, -2, -3, 2}, -3, -10, -2);
    }

    private static void runCase(int number, int[] values, int query, int expectedBefore, int expectedAfter)
    {
        System.out.printf("Case %d: Insertion order %s, query = %d%n", number, Arrays.toString(values), query);
        BinarySearchTree<Integer> tree = buildTree(values);
        InorderNeighbors exercise = new InorderNeighbors();
        check("Before", expectedBefore, () -> exercise.smaller(tree, query));
        check("After", expectedAfter, () -> exercise.greater(tree, query));
    }

    private static void check(String label, int expected, IntSupplier operation)
    {
        try
        {
            int actual = operation.getAsInt();
            System.out.printf("  %s | Expected: %d | Actual: %d | %s%n", label,
                    expected, actual, expected == actual ? "PASS" : "FAIL");
        }
        catch (RuntimeException error)
        {
            System.out.println("  " + label + " | FAIL: " + error);
        }
    }

    private static BinarySearchTree<Integer> buildTree(int[] values)
    {
        BinarySearchTree<Integer> tree = new BinarySearchTree<>();
        for (int value : values) { tree.insertR(value); }
        return tree;
    }
}
