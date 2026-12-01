package mk.ukim.finki.aud.aud8.ex4.starters;

import mk.ukim.finki.dataStructures.binarysearchtree.BinarySearchTree;

/**
 * <h2>Exercise 4: Inorder Predecessor and Successor</h2>
 *
 * <h3>Description</h3>
 * <p>Write functions that find the predecessor and successor of a given
 * value in an inorder traversal of a binary search tree. The value is
 * present in the tree.</p>
 *
 * <h3>Result</h3>
 * <p>The predecessor is the value immediately before the selected value,
 * and the successor is the value immediately after it. Following the
 * supplied example, return -1 when the corresponding neighbor does not exist.</p>
 *
 * <h3>Source</h3>
 * <p>07_Prebaruvacki_Drva.pdf, pages 28-30.</p>
 */
public class InorderNeighbors
{
    /**
     * Finds the predecessor of the given value.
     *
     * @param tree the binary search tree
     * @param value the value already present in the tree
     * @return the closest smaller value, or -1 if none exists
     */
    public int smaller(BinarySearchTree<Integer> tree, int value)
    {
        // TODO: Implement this method.
        return 0;
    }

    /**
     * Finds the successor of the given value.
     *
     * @param tree the binary search tree
     * @param value the value already present in the tree
     * @return the closest larger value, or -1 if none exists
     */
    public int greater(BinarySearchTree<Integer> tree, int value)
    {
        // TODO: Implement this method.
        return 0;
    }
}
