package mk.ukim.finki.aud.aud8.ex2.solved;

import mk.ukim.finki.dataStructures.binarysearchtree.BNode;
import mk.ukim.finki.dataStructures.binarysearchtree.BinarySearchTree;

/**
 * <h2>Exercise 2: Checking Whether a Binary Search Tree Is Balanced</h2>
 *
 * <h3>Description</h3>
 * <p>Implement a function that checks whether a binary search tree of
 * integers is balanced. At every node, the heights of the left and right
 * subtrees must differ by at most one.</p>
 *
 * <h3>Input and Result</h3>
 * <p>Build the tree by inserting the given integers in order. Report
 * {@code YES} for a balanced tree and {@code NO} otherwise.</p>
 *
 * <h3>Source</h3>
 * <p>07_Prebaruvacki_Drva.pdf, pages 24-25.</p>
 */
public class BalanceChecker
{
    /**
     * Checks whether the tree is height-balanced at every node.
     *
     * @param tree the binary search tree to check; it may be empty
     * @return true if the tree is balanced, or false otherwise
     */
    public boolean isBalanced(BinarySearchTree<Integer> tree)
    {
        return isBalancedR(tree.getRoot());
    }

    public boolean isBalancedR(BNode<Integer> node)
    {
        if (node == null) return true;

        int depthLeft = depth(node.left);
        int depthRight = depth(node.right);

        if (node.left != null)
        {
            depthLeft++;
        }

        if (node.right != null)
        {
            depthRight++;
        }

        int difference = Math.abs(depthLeft - depthRight);

        if (difference > 1)
        {
            return false;
        }
        return isBalancedR(node.left) && isBalancedR(node.right);
    }

    public int depth(BNode<Integer> node)
    {

        if (node == null)
        {
            return 0;
        }

        if (node.right == null && node.left == null)
        {
            return 0;
        }

        return 1 + Math.max(depth(node.left), depth(node.right));
    }
}
