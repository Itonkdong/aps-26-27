package mk.ukim.finki.aud.aud7.ex8.starters;

import mk.ukim.finki.dataStructures.tree.SLLTree;

/**
 * <h2>Exercise 8: Building a General Tree from Named Nodes</h2>
 *
 * <h3>Description</h3>
 * <p>Build a general tree of N nodes with distinct names. The input gives
 * the root name, followed by N-1 pairs containing an existing parent's name
 * and the name of a new child. Every parent already exists when its pair
 * is processed.</p>
 *
 * <h3>Input and Result</h3>
 * <p>The method receives the root name and the parent-child pairs in input
 * order and returns the constructed tree. New children are inserted first,
 * following the supplied general-tree structure and presentation example.</p>
 *
 * <h3>Example</h3>
 * <pre>
 * 7
 * Koren
 * Koren Jazol1
 * Koren Jazol2
 * Jazol1 Jazol3
 * Jazol3 Jazol4
 * Jazol2 Jazol5
 * Koren Jazol6
 *
 * Result:
 * Koren
 *  Jazol6
 *  Jazol2
 *   Jazol5
 *  Jazol1
 *   Jazol3
 *    Jazol4
 * </pre>
 *
 * <h3>Bonus / Homework</h3>
 * <p>This exercise is marked as bonus/homework in the presentation.</p>

 * <h3>Source</h3>
 * <p>06_Hierarhiski_Strukturi_Drva.pdf, pages 31-32.</p>
 */
public class NamedTreeBuilder
{
    /**
     * Builds a tree from the named root and the ordered parent-child pairs.
     *
     * @param rootName the root's name
     * @param parentChildPairs pairs whose first entry is the parent name and
     *                         second entry is the new child's name
     * @return the constructed general tree
     */
    public SLLTree<String> build(String rootName, String[][] parentChildPairs)
    {
        // TODO: Implement this method.
        return null;
    }
}
