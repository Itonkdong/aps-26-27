package mk.ukim.finki.aud.aud9.ex3.starters;

import mk.ukim.finki.dataStructures.graphs.undirected.unweighted.AdjacencyListGraph;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class Main
{
    public static void main(String[] args)
    {
        runCase(1, new int[][]{{1, 2}, {1, 3}, {2, 4}, {3, 5}}, 1, 2,
                List.of(List.of(1, 2, 4), List.of(1, 3, 5)));
        runCase(2, new int[][]{{1, 2}, {2, 3}, {3, 1}}, 1, 2,
                List.of(List.of(1, 2, 3), List.of(1, 3, 2)));
        runCase(3, new int[][]{{1, 2}, {2, 3}, {3, 1}}, 1, 3, List.of());
        runCase(4, new int[][]{}, 7, 0, List.of(List.of(7)));
        runCase(5, new int[][]{{1, 2}, {1, 3}, {2, 4}, {3, 4}, {4, 5}}, 1, 3,
                List.of(List.of(1, 2, 4, 3), List.of(1, 2, 4, 5),
                        List.of(1, 3, 4, 2), List.of(1, 3, 4, 5)));
    }

    private static void runCase(int number, int[][] edges, int start, int length, List<List<Integer>> expected)
    {
        System.out.printf("Case %d: Edges %s, start %d, length %d%n", number, Arrays.deepToString(edges), start, length);
        AdjacencyListGraph<Integer> graph = new AdjacencyListGraph<>();
        graph.addVertex(start);
        for (int[] edge : edges)
        {
            graph.addEdge(edge[0], edge[1]);
        }
        try
        {
            List<List<Integer>> actual = new PathsOfLength().pathsOfLengthN(graph, start, length);
            boolean passed = actual != null && actual.size() == expected.size()
                    && new HashSet<>(expected).equals(new HashSet<>(actual));
            System.out.printf("  Expected: %s | Actual: %s | %s%n", expected, actual, passed ? "PASS" : "FAIL");
        }
        catch (RuntimeException error)
        {
            System.out.println("  FAIL: " + error);
        }
    }
}
