package mk.ukim.finki.aud.aud9.ex2.starters;

import mk.ukim.finki.dataStructures.graphs.undirected.unweighted.AdjacencyListGraph;

import java.util.Arrays;

public class Main
{
    public static void main(String[] args)
    {
        runCase(1, new String[][]{{"Boston", "New York"}, {"New York", "Washington"},
                {"Washington", "Cincinnati"}, {"Boston", "Detroit"}, {"Detroit", "Cincinnati"}},
                "Boston", "Cincinnati", 2);
        runCase(2, new String[][]{{"A", "B"}}, "B", "A", 1);
        runCase(3, new String[][]{{"A", "B"}}, "A", "A", 0);
        runCase(4, new String[][]{{"A", "B"}, {"C", "D"}}, "A", "D", -1);
        runCase(5, new String[][]{{"A", "B"}, {"B", "C"}, {"C", "A"},
                {"C", "D"}, {"D", "E"}}, "A", "E", 3);
    }

    private static void runCase(int number, String[][] roads, String start, String destination, int expected)
    {
        System.out.printf("Case %d: %s to %s, roads %s%n", number, start, destination, Arrays.deepToString(roads));
        AdjacencyListGraph<String> graph = new AdjacencyListGraph<>();
        for (String[] road : roads)
        {
            graph.addEdge(road[0], road[1]);
        }
        try
        {
            int actual = new ShortestUnweightedPath().shortestPath(graph, start, destination);
            System.out.printf("  Expected: %d | Actual: %d | %s%n", expected, actual,
                    expected == actual ? "PASS" : "FAIL");
        }
        catch (RuntimeException error)
        {
            System.out.println("  FAIL: " + error);
        }
    }
}
