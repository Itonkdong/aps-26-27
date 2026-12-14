package mk.ukim.finki.aud.aud8.ex3.starters;

import mk.ukim.finki.dataStructures.binarysearchtree.BinarySearchTree;
import java.util.Arrays;

public class Main
{
    public static void main(String[] args)
    {
        runCase(1, new int[]{8, 2, 11, 1, 5, 19, 3, 6, 13}, 1, 19);
        runCase(2, new int[]{8, 2, 11, 1, 5, 19, 3, 6, 13}, 4, 8);
        runCase(3, new int[]{8, 2, 11, 1, 5, 19, 3, 6, 13}, 9, 1);
        runCase(4, new int[]{8, 2, 11, 1, 5, 10, 19, 3, 6, 13}, 4, 10);
        runCase(5, new int[]{42}, 1, 42);
    }

    private static void runCase(int number, int[] values, int k, int expected)
    {
        System.out.printf("Case %d: Insertion order %s, K = %d%n", number, Arrays.toString(values), k);
        try
        {
            int actual = new KthLargestElement().kthLargest(buildTree(values), k);
            System.out.printf("  Expected: %d | Actual: %d | %s%n",
                    expected, actual, expected == actual ? "PASS" : "FAIL");
        }
        catch (RuntimeException error)
        {
            System.out.println("  FAIL: " + error);
        }
    }

    private static BinarySearchTree<Integer> buildTree(int[] values)
    {
        BinarySearchTree<Integer> tree = new BinarySearchTree<>();
        for (int value : values) { tree.insertR(value); }
        return tree;
    }
}
