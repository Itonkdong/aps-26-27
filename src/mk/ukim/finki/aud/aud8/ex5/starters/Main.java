package mk.ukim.finki.aud.aud8.ex5.starters;

import mk.ukim.finki.dataStructures.binarysearchtree.BinarySearchTree;
import java.util.Arrays;

public class Main
{
    public static void main(String[] args)
    {
        runCase(1, new int[]{8, 2, 11, 1, 5, 19, 3, 6, 13}, 64);
        runCase(2, new int[]{10, 5, 20}, 35);
        runCase(3, new int[]{1, 2, 100, 50, 150}, 300);
        runCase(4, new int[]{42}, Integer.MIN_VALUE);
        runCase(5, new int[]{1, 2, 3, 4}, Integer.MIN_VALUE);
    }

    private static void runCase(int number, int[] values, int expected)
    {
        System.out.printf("Case %d: Insertion order %s%n", number, Arrays.toString(values));
        BinarySearchTree<Integer> tree = new BinarySearchTree<>();
        for (int value : values) { tree.insertR(value); }
        try
        {
            int actual = new MaximumLeafPathSum().maxPathSum(tree);
            System.out.printf("  Expected: %d | Actual: %d | %s%n",
                    expected, actual, expected == actual ? "PASS" : "FAIL");
        }
        catch (RuntimeException error)
        {
            System.out.println("  FAIL: " + error);
        }
    }
}
