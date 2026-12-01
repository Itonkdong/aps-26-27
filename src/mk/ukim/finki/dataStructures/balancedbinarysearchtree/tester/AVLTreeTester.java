package mk.ukim.finki.dataStructures.balancedbinarysearchtree.tester;

import mk.ukim.finki.dataStructures.balancedbinarysearchtree.AVLTree;
import java.util.Arrays;

/** Demonstrates the supplied AVL implementation using deterministic examples. */
public class AVLTreeTester
{
    public static void main(String[] args)
    {
        runCase(1, new int[]{30, 20, 10});
        runCase(2, new int[]{10, 20, 30});
        runCase(3, new int[]{30, 10, 20});
        runCase(4, new int[]{10, 30, 20});
        runCase(5, new int[]{8, 2, 11, 1, 5, 19, 3, 6, 13});
    }

    private static void runCase(int number, int[] values)
    {
        System.out.printf("Case %d: Insert %s%n", number, Arrays.toString(values));
        AVLTree<Integer> tree = new AVLTree<>();
        check(tree.isEmpty(), "Initially empty");
        for (int value : values) { tree.insert(value); }
        tree.insert(values[0]);
        for (int value : values) { check(Integer.valueOf(value).equals(tree.find(value)), "Find " + value); }
        check(tree.find(100) == null, "An absent value is not found");
        int[] sorted = values.clone();
        Arrays.sort(sorted);
        check(tree.findMin() == sorted[0] && tree.findMax() == sorted[sorted.length - 1], "Minimum and maximum");
        tree.print();
        tree.printTree();
        for (int value : values)
        {
            tree.remove(value);
            check(tree.find(value) == null, "Remove " + value);
        }
        check(tree.isEmpty(), "Empty after all removals");
        tree.insert(42);
        tree.makeEmpty();
        check(tree.isEmpty(), "Clearing the tree");
    }

    private static void check(boolean condition, String label)
    {
        if (!condition) { throw new AssertionError(label); }
        System.out.println("  PASS: " + label);
    }
}
