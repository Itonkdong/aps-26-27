package mk.ukim.finki.dataStructures.graphs.undirected.weighted.tester;

import mk.ukim.finki.dataStructures.graphs.undirected.weighted.AdjacencyListGraph;

import java.util.Map;

public class DijkstraTester
{
    public static void main(String[] args)
    {
        AdjacencyListGraph<Integer> graph = new AdjacencyListGraph<>();
        int[][] edges = {
                {0, 1, 4}, {0, 7, 8}, {1, 7, 11}, {1, 2, 8},
                {2, 3, 7}, {2, 5, 4}, {2, 8, 2}, {3, 4, 9},
                {3, 5, 14}, {4, 5, 10}, {5, 6, 2}, {6, 7, 1},
                {6, 8, 6}, {7, 8, 7}
        };
        for (int[] edge : edges) {
            graph.addEdge(edge[0], edge[1], edge[2]);
        }
        graph.addVertex(9);
        Map<Integer, Integer> distances = graph.shortestPath(0);
        Map<Integer, Integer> expected = Map.of(0, 0, 1, 4, 2, 12, 3, 19, 4, 21,
                5, 11, 6, 9, 7, 8, 8, 14, 9, Integer.MAX_VALUE);
        if (!distances.equals(expected)) {
            throw new AssertionError("Incorrect shortest distances: " + distances);
        }
        System.out.println("Distances from vertex 0: " + distances);
    }

}
