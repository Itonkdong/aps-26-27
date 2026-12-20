package mk.ukim.finki.dataStructures.graphs.undirected.weighted.tester;

import mk.ukim.finki.dataStructures.graphs.undirected.weighted.AdjacencyMatrixGraph;
import mk.ukim.finki.dataStructures.graphs.undirected.weighted.Edge;

import java.util.List;

public class SpanningTreeTester
{
    public static void main(String[] args)
    {
        AdjacencyMatrixGraph<Integer> graph = new AdjacencyMatrixGraph<>(9);
        for (int i = 0; i < graph.getVertexCount(); i++) {
            graph.addVertex(i, i);
        }
        int[][] edges = {
                {0, 1, 4}, {0, 7, 8}, {1, 7, 11}, {1, 2, 8},
                {2, 3, 7}, {2, 5, 4}, {2, 8, 2}, {3, 4, 9},
                {3, 5, 14}, {4, 5, 10}, {5, 6, 2}, {6, 7, 1},
                {6, 8, 6}, {7, 8, 7}
        };
        for (int[] edge : edges) {
            graph.addEdge(edge[0], edge[1], edge[2]);
        }
        check("Prim", graph.prim(0));
        check("Kruskal", graph.kruskal());
    }

    private static void check(String name, List<Edge> tree)
    {
        int weight = tree.stream().mapToInt(Edge::getWeight).sum();
        if (tree.size() != 8 || weight != 37) {
            throw new AssertionError(name + " should select eight edges with total weight 37.");
        }
        System.out.println(name + " selected " + tree.size() + " edges with total weight " + weight + ".");
    }
}
