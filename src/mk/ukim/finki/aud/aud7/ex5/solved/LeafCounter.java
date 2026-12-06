package mk.ukim.finki.aud.aud7.ex5.solved;

import mk.ukim.finki.dataStructures.binarytree.BNode;

/**
 * <h2>Exercise 5: Counting Leaves</h2>
 *
 * <h3>Description</h3>
 * <p>Write a function that returns the number of leaves in a given binary
 * tree. A leaf has no children.</p>

 * <h3>Source</h3>
 * <p>06_Hierarhiski_Strukturi_Drva.pdf, pages 25-26.</p>
 *
 * @param <E> the type of values stored in the tree
 */
public class LeafCounter<E>
{
    /**
     * Counting Leaves.
     *
     * @param root the root of the binary tree, or null for an empty tree
     * @return the number of leaves, or 0 for an empty tree
     */
    public int leaves(BNode<E> node)
    {
        if (node == null) return 0;

        if (node.left == null && node.right == null)
        {
            return 1 + leaves(node.left) + leaves(node.right);
        }

        return leaves(node.left) + leaves(node.right);
    }
}
