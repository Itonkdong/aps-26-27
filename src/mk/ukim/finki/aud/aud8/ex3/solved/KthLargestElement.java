package mk.ukim.finki.aud.aud8.ex3.solved;

import mk.ukim.finki.dataStructures.binarysearchtree.BinarySearchTree;

/**
 * <h2>Exercise 3: Finding the Kth Largest Element</h2>
 *
 * <h3>Description</h3>
 * <p>Implement a function that finds the Kth largest element in a binary
 * search tree of integers.</p>
 *
 * <h3>Input and Result</h3>
 * <p>The integers are inserted into the tree in the supplied order.
 * K is one-based: K = 1 requests the largest element. The supplied
 * tree contains at least K distinct values.</p>
 *
 * <h3>Source</h3>
 * <p>07_Prebaruvacki_Drva.pdf, pages 26-27.</p>
 */
public class KthLargestElement
{
    /**
     * Finds the element at the requested position in descending order.
     *
     * @param tree the binary search tree
     * @param k the one-based rank, between 1 and the number of distinct values
     * @return the kth largest element
     */
    public int kthLargest(BinarySearchTree<Integer> tree, int k)
    {
        if (k == 1)
        {
            return tree.findMax();
        }

        Integer max = tree.findMax();
        tree.remove(max);
        return kthLargest(tree, k - 1);
    }
}
