package mk.ukim.finki.aud.aud10.ex3.starters;

import mk.ukim.finki.dataStructures.graphs.undirected.weighted.AdjacencyListGraph;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class Main
{
    public static void main(String[] args)
    {
        runCase(1, "Pressure equals one user's elevation", new int[]{100, 0, 0, 9, 10},
                new int[][]{{0, 1, 30}, {1, 2, 50}, {2, 3, 5}, {2, 4, 5}},
                new int[][]{{2, 3, 2}, {2, 4, 2}}, List.of(4));
        runCase(2, "Water can reach the user by another route", new int[]{30, 0, 0, 4},
                new int[][]{{0, 1, 4}, {1, 3, 3}, {0, 2, 5}, {2, 3, 6}},
                new int[][]{{0, 1, 10}}, List.of());
        runCase(3, "Faults affect two different branches", new int[]{100, 0, 12, 15, 7},
                new int[][]{{0, 1, 20}, {1, 2, 20}, {1, 3, 40}, {0, 4, 15}},
                new int[][]{{1, 0, 3}, {0, 4, 7}}, List.of(3, 4));
        runCase(4, "No faults", new int[]{20, 0, 3}, new int[][]{{0, 1, 4}, {1, 2, 8}},
                new int[][]{}, List.of());
        runCase(5, "Direct users with different pressure", new int[]{20, 4, 5},
                new int[][]{{0, 1, 4}, {0, 2, 10}}, new int[][]{{1, 0, 4}}, List.of(1));
    }

    private static void runCase(int number, String label, int[] values, int[][] pipes, int[][] faults,
                                List<Integer> expected)
    {
        System.out.printf("Case %d: %s, values %s, pipes %s, faults %s%n", number, label, Arrays.toString(values),
                Arrays.deepToString(pipes), Arrays.deepToString(faults));
        AdjacencyListGraph<Integer> network = new AdjacencyListGraph<>();
        for (int i = 0; i < values.length; i++)
        {
            network.addVertex(i);
        }
        for (int[] pipe : pipes)
        {
            network.addEdge(pipe[0], pipe[1], pipe[2]);
        }
        try
        {
            List<Integer> actual = new Plumbing().usersWithoutWater(network, values, faults);
            boolean passed = actual != null && actual.size() == expected.size() && new HashSet<>(expected).equals(new HashSet<>(actual));
            System.out.printf("  Expected: %s | Actual: %s | %s%n", expected, actual, passed ? "PASS" : "FAIL");
        }
        catch (RuntimeException error)
        {
            System.out.println("  FAIL: " + error);
        }
    }
}
