package mk.ukim.finki.aud.aud8.ex6.starters;

import mk.ukim.finki.dataStructures.binarysearchtree.BinarySearchTree;

/**
 * <h2>Exercise 6: Predecessor and Successor of an Absent Value</h2>
 *
 * <h3>Description</h3>
 * <p>Modify the functions from exercise 4 so that they also find the
 * predecessor and successor of a value that is not present in the tree.
 * They must also handle cases where no smaller or larger element exists.</p>
 *
 * <h3>Result</h3>
 * <p>Return the largest value strictly smaller than the query and the
 * smallest value strictly larger than it. Keep exercise 4's -1 result
 * when the corresponding value does not exist.</p>
 *
 * <h3>Homework</h3>
 * <p>This exercise is marked as homework in the presentation.</p>
 *
 * <h3>Source</h3>
 * <p>07_Prebaruvacki_Drva.pdf, pages 36.</p>
 */
public class ExtendedInorderNeighbors
{
    /**
     * Finds the predecessor of the given value.
     *
     * @param tree the binary search tree
     * @param value the query value, which may be absent from the tree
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
     * @param value the query value, which may be absent from the tree
     * @return the closest larger value, or -1 if none exists
     */
    public int greater(BinarySearchTree<Integer> tree, int value)
    {
        // TODO: Implement this method.
        return 0;
    }
}
