package mk.ukim.finki.aud.aud10.ex2.starters;

import mk.ukim.finki.dataStructures.graphs.undirected.weighted.AdjacencyMatrixGraph;
import mk.ukim.finki.dataStructures.graphs.undirected.weighted.Edge;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main
{
    public static void main(String[] args)
    {
        runCase(1, "No previous repairs", 3, new int[][]{{0, 1, 4}, {1, 2, 1}, {0, 2, 8}},
                new int[][]{}, 2, 5);
        runCase(2, "Two separate groups of repaired roads", 4,
                new int[][]{{0, 1, 9}, {2, 3, 9}, {1, 2, 4}, {0, 3, 7}},
                new int[][]{{0, 1}, {2, 3}}, 1, 4);
        runCase(3, "Already connected", 3, new int[][]{{0, 1, 5}, {1, 2, 8}},
                new int[][]{{0, 1}, {1, 2}}, 0, 0);
        runCase(4, "Several equally good repair plans", 3, new int[][]{{0, 1, 2}, {1, 2, 2}, {0, 2, 2}},
                new int[][]{}, 2, 4);
        runCase(5, "Repaired roads form a cycle", 5, new int[][]{{0, 1, 9}, {1, 2, 8}, {0, 2, 7},
                {2, 3, 3}, {1, 3, 5}, {3, 4, 2}, {0, 4, 20}},
                new int[][]{{0, 1}, {1, 2}, {0, 2}}, 2, 5);
    }

    private static void runCase(int number, String label, int cities, int[][] roads,
                                int[][] repaired, int expectedCount, long expectedTime)
    {
        System.out.printf("Case %d: %s, roads %s, repaired %s%n",
                number, label, Arrays.deepToString(roads), Arrays.deepToString(repaired));
        AdjacencyMatrixGraph<String> network = new AdjacencyMatrixGraph<>(cities);
        for (int i = 0; i < cities; i++)
        {
            network.addVertex(i, Character.toString('A' + i));
        }
        for (int[] road : roads)
        {
            network.addEdge(road[0], road[1], road[2]);
        }
        try
        {
            List<Edge> plan = new Flood().roadsToRepair(network, repaired);
            long time = 0;
            List<String> cityPairs = new ArrayList<>();
            if (plan != null)
            {
                for (Edge edge : plan)
                {
                    time += edge.getWeight();
                    cityPairs.add(network.getVertex(edge.getFrom()) + "-" + network.getVertex(edge.getTo()));
                }
            }
            boolean passed = plan != null && plan.size() == expectedCount && time == expectedTime
                    && connectsCities(cities, roads, repaired, plan);
            String actual = plan == null ? "no plan" : plan.size() + " roads, time " + time + ", " + cityPairs;
            System.out.printf("  Expected: %d roads, time %d | Actual: %s | %s%n",
                    expectedCount, expectedTime, actual, passed ? "PASS" : "FAIL");
        }
        catch (RuntimeException error)
        {
            System.out.println("  FAIL: " + error);
        }
    }

    private static boolean connectsCities(int cities, int[][] roads, int[][] repaired, List<Edge> plan)
    {
        int[][] times = new int[cities][cities];
        boolean[][] passable = new boolean[cities][cities];
        for (int[] road : roads)
        {
            times[road[0]][road[1]] = times[road[1]][road[0]] = road[2];
        }
        for (int[] road : repaired)
        {
            passable[road[0]][road[1]] = passable[road[1]][road[0]] = true;
        }
        for (Edge edge : plan)
        {
            int from = edge.getFrom();
            int to = edge.getTo();
            if (passable[from][to] || times[from][to] == 0 || times[from][to] != edge.getWeight())
            {
                return false;
            }
            passable[from][to] = passable[to][from] = true;
        }

        boolean[] visited = new boolean[cities];
        ArrayDeque<Integer> pending = new ArrayDeque<>();
        visited[0] = true;
        pending.add(0);
        int reached = 0;
        while (!pending.isEmpty())
        {
            int city = pending.remove();
            reached++;
            for (int next = 0; next < cities; next++)
            {
                if (passable[city][next] && !visited[next])
                {
                    visited[next] = true;
                    pending.add(next);
                }
            }
        }
        return reached == cities;
    }
}
