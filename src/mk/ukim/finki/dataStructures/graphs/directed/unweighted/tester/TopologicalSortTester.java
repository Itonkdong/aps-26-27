package mk.ukim.finki.dataStructures.graphs.directed.unweighted.tester;

import mk.ukim.finki.dataStructures.graphs.directed.unweighted.AdjacencyListGraph;

import java.util.HashSet;
import java.util.List;

public class TopologicalSortTester
{
    public static void main(String[] args)
    {
        AdjacencyListGraph<Integer> graph = new AdjacencyListGraph<>();
        int[][] edges = {
                {0, 1}, {0, 7}, {1, 7}, {1, 2},
                {2, 3}, {2, 5}, {2, 8}, {3, 4},
                {3, 5}, {4, 5}, {5, 6}, {6, 7},
                {6, 8}
        };
        for (int[] edge : edges) {
            graph.addEdge(edge[0], edge[1]);
        }
        List<Integer> order = graph.topologicalSort();
        if (order.size() != 9 || new HashSet<>(order).size() != 9) {
            throw new AssertionError("Expected all nine vertices once.");
        }
        for (int[] edge : edges) {
            if (order.indexOf(edge[0]) >= order.indexOf(edge[1])) {
                throw new AssertionError("An edge points backward in the topological order.");
            }
        }
        System.out.println("Topological order: " + order);
    }

}
