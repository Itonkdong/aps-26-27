package mk.ukim.finki.aud.aud8.ex6.starters;

import mk.ukim.finki.dataStructures.binarysearchtree.BinarySearchTree;
import java.util.Arrays;
import java.util.function.IntSupplier;

public class Main
{
    public static void main(String[] args)
    {
        runCase(1, new int[]{8, 2, 11, 1, 5, 19, 3, 6, 13}, 4, 3, 5);
        runCase(2, new int[]{8, 2, 11, 1, 5, 19, 3, 6, 13}, 0, -1, 1);
        runCase(3, new int[]{8, 2, 11, 1, 5, 19, 3, 6, 13}, 20, 19, -1);
        runCase(4, new int[]{8, 2, 11, 1, 5, 19, 3, 6, 13}, 8, 6, 11);
        runCase(5, new int[]{}, 7, -1, -1);
    }

    private static void runCase(int number, int[] values, int query, int expectedBefore, int expectedAfter)
    {
        System.out.printf("Case %d: Insertion order %s, query = %d%n", number, Arrays.toString(values), query);
        BinarySearchTree<Integer> tree = buildTree(values);
        ExtendedInorderNeighbors exercise = new ExtendedInorderNeighbors();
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
