package mk.ukim.finki.aud.aud9.ex2.solved;

import mk.ukim.finki.dataStructures.graphs.undirected.unweighted.AdjacencyListGraph;

import java.util.*;

/**
 * <h2>Exercise 2: Fewest Roads Between Cities</h2>
 *
 * <h3>Description</h3>
 * <p>Given cities connected by two-way roads, find the fewest roads that must
 * be used to travel from the starting city to the destination.</p>
 *
 * <h3>Result</h3>
 * <p>Return the number of roads, or {@code -1} if no route exists.</p>
 *
 * <h3>Source</h3>
 * <p>08_Grafovi_Voved.pdf, pages 52–55.</p>
 */
public class ShortestUnweightedPath
{
    /**
     * Finds the minimum number of edges from the starting city to the destination.
     *
     * @param graph     the unweighted road graph
     * @param startCity the starting city
     * @param endCity   the destination city
     * @return the minimum road count, or -1 if the destination is unreachable
     */
    public int shortestPath(AdjacencyListGraph<String> graph, String startCity, String endCity)
    {
        if (startCity.equals(endCity)) return 0;

        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();
        HashMap<String, String> paths = new HashMap<>();

        paths.put(startCity, startCity);

        queue.add(startCity);

        while (!queue.isEmpty())
        {
            String vertex = queue.poll();

            if (visited.contains(vertex))
            {
                continue;
            }

            if (vertex.equals(endCity)) break;

            System.out.print(vertex + " ");
            visited.add(vertex);

            for (String neighbor : graph.getNeighbors(vertex))
            {
                paths.putIfAbsent(neighbor, vertex);
                queue.add(neighbor);
            }
        }

        if (!paths.containsKey(endCity)) return -1;

        String destinaiton = endCity;
        int distance = 0;

        while (true)
        {
            String source = paths.get(destinaiton);
            distance++;

            if (source.equals(startCity)) break;

            destinaiton = source;

        }

        return distance;

    }
}
