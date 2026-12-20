package mk.ukim.finki.aud.aud10.ex1.starters;

import mk.ukim.finki.dataStructures.graphs.undirected.weighted.AdjacencyListGraph;

/**
 * <h2>Exercise 1: Shortest Road Distance from Skopje</h2>
 *
 * <h3>Description</h3>
 * <p>Given a map of two-way roads between cities and the length of each road,
 * find the minimum total distance from Skopje to the requested destination.</p>
 *
 * <h3>Result</h3>
 * <p>Return the shortest distance. For a known city with no connecting route,
 * use {@link Integer#MAX_VALUE}, as in the supplied graph implementation.</p>
 *
 * <h3>Source</h3>
 * <p>09_Grafovi_Algoritmi.pdf, pages 39–40.</p>
 */
public class ShortestPaths
{
    /**
     * Finds the shortest road distance from Skopje.
     *
     * @param graph the weighted road graph, including Skopje and the destination
     * @param destination the city to reach
     * @return the minimum total distance, or Integer.MAX_VALUE if it is unreachable
     */
    public int shortestDistance(AdjacencyListGraph<String> graph, String destination)
    {
        // TODO: Implement this method.
        return -1;
    }
}
