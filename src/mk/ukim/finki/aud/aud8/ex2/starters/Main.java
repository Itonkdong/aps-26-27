package mk.ukim.finki.aud.aud8.ex2.starters;

import mk.ukim.finki.dataStructures.binarysearchtree.BinarySearchTree;
import java.util.Arrays;

public class Main
{
    public static void main(String[] args)
    {
        runCase(1, new int[]{8, 2, 11, 1, 5, 19, 3, 6, 13}, false);
        runCase(2, new int[]{8, 2, 11, 1, 5, 10, 19, 3, 6, 13}, true);
        runCase(3, new int[]{}, true);
        runCase(4, new int[]{42}, true);
        runCase(5, new int[]{1, 2, 3, 4, 5}, false);
    }

    private static void runCase(int number, int[] values, boolean expected)
    {
        System.out.printf("Case %d: Insertion order %s%n", number, Arrays.toString(values));
        try
        {
            boolean actual = new BalanceChecker().isBalanced(buildTree(values));
            System.out.printf("  Expected: %s | Actual: %s | %s%n", expected ? "YES" : "NO",
                    actual ? "YES" : "NO", expected == actual ? "PASS" : "FAIL");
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
