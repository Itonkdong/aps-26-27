package mk.ukim.finki.aud.aud10.ex1.starters;

import mk.ukim.finki.dataStructures.graphs.undirected.weighted.AdjacencyListGraph;

import java.util.Arrays;

public class Main
{
    private record Road(String from, String to, int length) { }

    public static void main(String[] args)
    {
        runCase(1, "Direct road", "Veles", 50, new Road("Skopje", "Veles", 50));
        runCase(2, "Two roads cost less than one", "Bitola", 110,
                new Road("Skopje", "Bitola", 170), new Road("Skopje", "Veles", 50), new Road("Veles", "Bitola", 60));
        runCase(3, "Roads work in both directions", "Tetovo", 45, new Road("Tetovo", "Skopje", 45));
        runCase(4, "Two equally short routes", "Ohrid", 100,
                new Road("Skopje", "Tetovo", 40), new Road("Tetovo", "Ohrid", 60),
                new Road("Skopje", "Veles", 55), new Road("Veles", "Ohrid", 45));
        runCase(5, "Disconnected destination", "Ohrid", Integer.MAX_VALUE,
                new Road("Skopje", "Veles", 50), new Road("Ohrid", "Struga", 15));
    }

    private static void runCase(int number, String label, String destination, int expected, Road... roads)
    {
        System.out.printf("Case %d: %s, destination %s, roads %s%n", number, label, destination, Arrays.toString(roads));
        AdjacencyListGraph<String> graph = new AdjacencyListGraph<>();
        for (Road road : roads)
        {
            graph.addEdge(road.from(), road.to(), road.length());
        }
        try
        {
            int actual = new ShortestPaths().shortestDistance(graph, destination);
            System.out.printf("  Expected: %s | Actual: %s | %s%n", distanceText(expected), distanceText(actual),
                    expected == actual ? "PASS" : "FAIL");
        }
        catch (RuntimeException error)
        {
            System.out.println("  FAIL: " + error);
        }
    }

    private static String distanceText(int distance)
    {
        return distance == Integer.MAX_VALUE ? "unreachable" : Integer.toString(distance);
    }
}
