package mk.ukim.finki.aud.aud10.ex2.starters;

import mk.ukim.finki.dataStructures.graphs.undirected.weighted.AdjacencyMatrixGraph;
import mk.ukim.finki.dataStructures.graphs.undirected.weighted.Edge;

import java.util.List;

/**
 * <h2>Exercise 2: Reconnect Cities After a Flood</h2>
 *
 * <h3>Description</h3>
 * <p>A flood has damaged the roads between cities. Each road has an estimated
 * repair time, and some roads are already passable. Choose the additional roads
 * that make it possible to travel between every pair of cities and minimize the
 * total time needed for the additional repairs.</p>
 *
 * <h3>Input and Result</h3>
 * <p>The graph includes all candidate roads with their repair times. The
 * already repaired roads are given as pairs of city indices. Report the
 * number of additional repairs, their total repair time, and the city pairs
 * for those roads. Any plan with minimum total time is acceptable.</p>
 *
 * <h3>Source</h3>
 * <p>09_Grafovi_Algoritmi.pdf, pages 41–45.</p>
 */
public class Flood
{
    /**
     * Chooses additional roads to repair.
     *
     * @param network the undirected graph of cities and positive repair times
     * @param repairedRoads pairs of city indices whose connecting road is already passable
     * @return the roads to repair, with their original weights
     */
    public List<Edge> roadsToRepair(AdjacencyMatrixGraph<String> network, int[][] repairedRoads)
    {
        // TODO: Implement this method.
        return List.of();
    }
}
