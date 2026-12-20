package mk.ukim.finki.aud.aud9.ex3.starters;

import mk.ukim.finki.dataStructures.graphs.undirected.unweighted.AdjacencyListGraph;

import java.util.List;

/**
 * <h2>Exercise 3: Paths of a Given Length</h2>
 *
 * <h3>Description</h3>
 * <p>Find all paths of length N starting at a given vertex in an undirected,
 * unweighted graph. A path cannot contain the same vertex twice.</p>
 *
 * <h3>Result</h3>
 * <p>List each path from its starting vertex onward. Length is measured in edges,
 * and the order in which paths are listed does not matter.</p>
 *
 * <h3>Source</h3>
 * <p>08_Grafovi_Voved.pdf, pages 56–58.</p>
 */
public class PathsOfLength
{
    /**
     * Finds the simple paths of the required length.
     *
     * @param graph the undirected input graph
     * @param start the starting vertex
     * @param length the required number of edges
     * @return the matching paths in any order
     */
    public List<List<Integer>> pathsOfLengthN(AdjacencyListGraph<Integer> graph, int start, int length)
    {
        // TODO: Implement this method.
        return List.of();
    }
}
