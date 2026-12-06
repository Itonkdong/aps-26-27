package mk.ukim.finki.aud.aud7.ex7.solved;

import mk.ukim.finki.dataStructures.binarytree.BNode;

/**
 * <h2>Exercise 7: Mirroring a Binary Tree</h2>
 *
 * <h3>Description</h3>
 * <p>Write a function that transforms a binary tree by exchanging the roles
 * of the left and right child pointers at every node. The resulting tree must
 * be a symmetric reflection of the original tree.</p>

 * <h3>Source</h3>
 * <p>06_Hierarhiski_Strukturi_Drva.pdf, pages 29-30.</p>
 *
 * @param <E> the type of values stored in the tree
 */
public class TreeMirror<E>
{
    /**
     * Mirrors the tree by changing the links of its existing nodes.
     *
     * @param root the root of the binary tree, or null for an empty tree
     */
    public void mirror(BNode<E> node)
    {
        if (node == null) return;

        BNode<E> tmp = node.left;
        node.left = node.right;
        node.right = tmp;

        mirror(node.left);
        mirror(node.right);


    }
}
