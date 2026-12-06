package mk.ukim.finki.aud.aud7.ex4.solved;

import mk.ukim.finki.dataStructures.binarytree.BNode;

/**
 * <h2>Exercise 4: Counting Internal Nodes</h2>
 *
 * <h3>Description</h3>
 * <p>Write a function that returns the number of internal (non-leaf) nodes
 * in a given binary tree. An internal node has at least one child.</p>
 *
 * <h3>Source</h3>
 * <p>06_Hierarhiski_Strukturi_Drva.pdf, pages 23-24.</p>
 *
 * @param <E> the type of values stored in the tree
 */
public class InternalNodeCounter<E>
{
    /**
     * Counting Internal Nodes.
     *
     * @param root the root of the binary tree, or null for an empty tree
     * @return the number of internal nodes, or 0 for an empty tree
     */
    public int insideNodes(BNode<E> node)
    {
        if (node == null) return 0;

        if (node.left == null && node.right == null)
        {
            return insideNodes(node.left) + insideNodes(node.right);
        }

        return 1 + insideNodes(node.left) + insideNodes(node.right);
    }
}
