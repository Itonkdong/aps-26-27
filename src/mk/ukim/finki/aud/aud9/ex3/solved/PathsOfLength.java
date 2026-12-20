package mk.ukim.finki.aud.aud9.ex3.solved;

import mk.ukim.finki.dataStructures.graphs.undirected.unweighted.AdjacencyListGraph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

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
     * @param graph  the undirected input graph
     * @param start  the starting vertex
     * @param length the required number of edges
     * @return the matching paths in any order
     */
    public List<List<Integer>> pathsOfLengthN(AdjacencyListGraph<Integer> graph, int start, int length)
    {
        HashMap<Integer, List<List<Integer>>> index = new HashMap<>();

        int distance = 0;

        index.put(distance, new ArrayList<>());

        ArrayList<Integer> zeroPath = new ArrayList<>();
        zeroPath.add(start);

        index.get(distance).add(zeroPath);

        List<List<Integer>> previousPaths = index.get(distance);
        distance++;

        while (distance <= length)
        {
            index.put(distance, new ArrayList<>());

            for (List<Integer> path : previousPaths)
            {
                Integer lastVertex = path.getLast();
                Set<Integer> neighbors = graph.getNeighbors(lastVertex);
                for (Integer neighbor : neighbors)
                {
                    if (path.contains(neighbor))
                    {
                        continue;
                    }

                    List<Integer> newPath = new ArrayList<>(path);
                    newPath.add(neighbor);
                    index.get(distance).add(newPath);
                }
            }
            previousPaths = index.get(distance);
            distance++;
        }


        return index.get(length);

    }
}
