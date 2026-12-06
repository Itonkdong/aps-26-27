package mk.ukim.finki.aud.aud7.ex6.solved;

import mk.ukim.finki.dataStructures.binarytree.BNode;

/**
 * <h2>Exercise 6: Maximum Depth of a Binary Tree</h2>
 *
 * <h3>Description</h3>
 * <p>Write a function that returns the maximum depth of a given binary tree:
 * the longest path from the root to a leaf. Measure this path in edges.
 * A tree containing only its root has depth 0.</p>
 *
 * <h3>Source</h3>
 * <p>06_Hierarhiski_Strukturi_Drva.pdf, pages 27-28.</p>
 *
 * @param <E> the type of values stored in the tree
 */
public class TreeDepth<E>
{
    /**
     * Maximum Depth of a Binary Tree.
     *
     * @param root the root of the binary tree, or null for an empty tree
     * @return the maximum depth in edges, or 0 for an empty tree
     */
    public int depth(BNode<E> node)
    {
        if (node == null) return 0;

        if (node.right == null && node.left == null) return 0;

        return 1 + Math.max(
                depth(node.left),
                depth(node.right)
        );

    }
}
