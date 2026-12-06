package mk.ukim.finki.aud.aud7.ex2.solved;

import mk.ukim.finki.dataStructures.tree.SLLTree;

/**
 * <h2>Exercise 2: Degree of a General Tree</h2>
 *
 * <h3>Description</h3>
 * <p>Write a method that calculates the degree of a tree: the largest number
 * of children belonging to any one node. A leaf has degree 0.</p>
 *
 * <h3>Source</h3>
 * <p>06_Hierarhiski_Strukturi_Drva.pdf, pages 12-13.</p>
 *
 * @param <E> the type of values stored in the tree
 */
public class TreeDegree<E>
{
    /**
     * Calculates the largest number of children of any node in the tree.
     *
     * @param tree the general tree to examine
     * @return the degree of the tree, or 0 for an empty tree
     */
    public int countMaxChildren(SLLTree<E> tree)
    {

        return countMaxChildrenR(tree, tree.root);
    }

    public int countMaxChildrenR(SLLTree<E> tree, SLLTree<E>.SLLNode<E> node)
    {

        if (node == null) return 0;

        int childCount = tree.childCount(node);
        int max = childCount;

        SLLTree<E>.SLLNode<E> child = node.firstChild;
        while (child != null)
        {
            int currentChildCount = countMaxChildrenR(tree, child);
            if (currentChildCount > max)
            {
                max = currentChildCount;
            }
            child = child.sibling;
        }
        return max;
    }
}
