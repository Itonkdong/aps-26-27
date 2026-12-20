package mk.ukim.finki.aud.aud10.ex3.starters;

import mk.ukim.finki.dataStructures.graphs.undirected.weighted.AdjacencyListGraph;

import java.util.List;

/**
 * <h2>Exercise 3: Identify Users Without Water</h2>
 *
 * <h3>Description</h3>
 * <p>A water network has a source, distribution nodes, and end users.
 * Each pipe has a pressure loss. Faults multiply the loss on the affected pipes.
 * Determine which end users can no longer receive water after those faults.</p>
 *
 * <h3>Input and Result</h3>
 * <p>The source is node 0. Its input value is the initial pressure.
 * The values for distribution nodes are zero, and the values for end users are
 * their elevations. Each fault specifies a pipe and a multiplier. An end user
 * receives water if there is a route whose total pressure loss leaves pressure
 * strictly greater than that user's elevation. Return the IDs of the end users
 * who receive no water.</p>
 *
 * <h3>Source</h3>
 * <p>09_Grafovi_Algoritmi.pdf, pages 46–49.</p>
 */
public class Plumbing
{
    /**
     * Finds the end users without water after the given faults.
     *
     * @param network the original undirected pipe network with pressure losses as edge weights
     * @param values the source pressure at index 0 and the elevation of each other node
     * @param faults triples consisting of the two pipe endpoints and the loss multiplier
     * @return the IDs of affected end users
     */
    public List<Integer> usersWithoutWater(AdjacencyListGraph<Integer> network, int[] values, int[][] faults)
    {
        // TODO: Implement this method.
        return List.of();
    }
}
