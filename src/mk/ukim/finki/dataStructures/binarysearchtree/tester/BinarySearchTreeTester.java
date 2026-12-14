package mk.ukim.finki.dataStructures.binarysearchtree.tester;

import mk.ukim.finki.dataStructures.binarysearchtree.BinarySearchTree;

/** Demonstrates the original BST's insertion, search, deletion, and printing. */
public class BinarySearchTreeTester
{
    public static void main(String[] args)
    {
        BinarySearchTree<Integer> tree = new BinarySearchTree<>();
        check(tree.isEmpty() && tree.findMin() == null && tree.findMax() == null,
                "An empty tree has no minimum or maximum");
        int[] values = {8, 2, 11, 1, 5, 19, 3, 6, 13};
        for (int value : values) { tree.insertR(value); }
        tree.insertR(5);
        check(tree.findMin() == 1 && tree.findMax() == 19, "Minimum and maximum");
        check(tree.find(5).info == 5 && tree.find(4) == null, "Present and absent keys");
        System.out.println("Original tree (sorted):");
        tree.printTree();
        tree.printTreeWithIndent();
        tree.remove(1);
        check(tree.find(1) == null && tree.findMin() == 2, "Removing a leaf");
        tree.remove(19);
        check(tree.find(19) == null && tree.find(13) != null, "Removing a node with one child");
        tree.remove(8);
        check(tree.find(8) == null && tree.find(11) != null, "Removing a node with two children");
        tree.remove(100);
        check(tree.findMax() == 13, "Removing an absent key preserves the tree");
        System.out.println("Tree after removals (sorted):");
        tree.printTree();
        tree.makeEmpty();
        check(tree.isEmpty() && tree.getRoot() == null, "Clearing the tree");
    }

    private static void check(boolean condition, String label)
    {
        if (!condition) { throw new AssertionError(label); }
        System.out.println("PASS: " + label);
    }
}
