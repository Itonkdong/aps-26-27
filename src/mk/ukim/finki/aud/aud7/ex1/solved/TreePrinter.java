package mk.ukim.finki.aud.aud7.ex1.solved;

import mk.ukim.finki.dataStructures.tree.SLLTree;

/**
 * <h2>Exercise 1: Printing a General Tree</h2>
 *
 * <h3>Description</h3>
 * <p>Write a method that prints the nodes of a tree, one node per line.
 * Before each node's content, print as many spaces as its level in the tree.
 * The root is at level 0. Visit children in the order stored in the tree.</p>
 * <h3>Example</h3>
 * <pre>
 * Root
 *  Child
 *   Grandchild
 * </pre>
 *
 * <h3>Source</h3>
 * <p>06_Hierarhiski_Strukturi_Drva.pdf, pages 9-11.</p>
 *
 * @param <E> the type of values stored in the tree
 */
public class TreePrinter<E>
{
    /**
     * Prints the tree with one space of indentation per level.
     *
     * @param tree the general tree to print; it may be empty
     */
    public void printTree(SLLTree<E> tree)
    {
        printTreeR(tree.root, 0);
    }

    public void printTreeR(SLLTree<E>.SLLNode<E> node, int indent)
    {

        if (node == null) return;

        System.out.println(" ".repeat(indent) + node.element);

        printTreeR(node.firstChild, indent + 1);
        printTreeR(node.sibling, indent);
    }
}
