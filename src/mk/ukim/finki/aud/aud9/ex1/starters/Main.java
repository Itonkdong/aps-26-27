package mk.ukim.finki.aud.aud9.ex1.starters;

import mk.ukim.finki.dataStructures.graphs.undirected.unweighted.AdjacencyListGraph;
import mk.ukim.finki.dataStructures.graphs.undirected.unweighted.AdjacencyMatrixGraph;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Main
{
    public static void main(String[] args)
    {
        runCase(1, "Four connected vertices", 4, new int[][]{{0, 1}, {0, 2}, {1, 3}});
        runCase(2, "No vertices", 0, new int[][]{});
        runCase(3, "Isolated vertex", 1, new int[][]{});
        runCase(4, "Disconnected graph with an isolated vertex", 5, new int[][]{{0, 1}, {2, 3}});
        runCase(5, "Cycle", 3, new int[][]{{0, 1}, {1, 2}, {2, 0}});
    }

    private static void runCase(int number, String label, int size, int[][] edges)
    {
        System.out.printf("Case %d: %s, edges %s%n", number, label, Arrays.deepToString(edges));
        AdjacencyMatrixGraph<Character> matrix = new AdjacencyMatrixGraph<>(size);
        Map<Character, Set<Character>> expected = new HashMap<>();
        for (int i = 0; i < size; i++)
        {
            char vertex = (char) ('A' + i);
            matrix.addVertex(i, vertex);
            expected.put(vertex, new HashSet<>());
        }
        for (int[] edge : edges)
        {
            matrix.addEdge(edge[0], edge[1]);
            char from = matrix.getVertex(edge[0]);
            char to = matrix.getVertex(edge[1]);
            expected.get(from).add(to);
            expected.get(to).add(from);
        }
        try
        {
            AdjacencyListGraph<Character> converted = new AdjacencyListConverter<Character>().toAdjacencyList(matrix);
            Map<Character, Set<Character>> actual = null;
            if (converted != null)
            {
                actual = new HashMap<>();
                for (char vertex : converted.getVertices())
                {
                    actual.put(vertex, converted.getNeighbors(vertex));
                }
            }
            System.out.printf("  Expected: %s | Actual: %s | %s%n", expected, actual,
                    expected.equals(actual) ? "PASS" : "FAIL");
        }
        catch (RuntimeException error)
        {
            System.out.println("  FAIL: " + error);
        }
    }
}
