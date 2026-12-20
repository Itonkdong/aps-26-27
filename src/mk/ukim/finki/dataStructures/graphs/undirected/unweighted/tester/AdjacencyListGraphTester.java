package mk.ukim.finki.dataStructures.graphs.undirected.unweighted.tester;

import mk.ukim.finki.dataStructures.graphs.undirected.unweighted.AdjacencyListGraph;

import java.util.Set;

public class    AdjacencyListGraphTester
{
    public static void main(String[] args)
    {
        AdjacencyListGraph<Character> graph = new AdjacencyListGraph<>();
        graph.addEdge('A', 'B');
        graph.addEdge('B', 'C');
        graph.addEdge('C', 'D');
        graph.addEdge('D', 'G');
        graph.addEdge('G', 'J');
        graph.addEdge('B', 'F');
        graph.addEdge('F', 'I');
        graph.addEdge('A', 'E');
        System.out.print(graph);
        System.out.print("Recursive depth-first search: ");
        graph.DFS('A');
        System.out.print("\nIterative depth-first search: ");
        graph.DFSNonRecursive('A');
        System.out.print("\nBreadth-first search: ");
        graph.BFS('A');
        System.out.println();

        graph.removeEdge('A', 'E');
        graph.removeVertex('B');
        if (!graph.getNeighbors('A').isEmpty() || !graph.getNeighbors('C').equals(Set.of('D'))
                || graph.getVertices().contains('B') || !graph.getNeighbors('E').isEmpty()) {
            throw new AssertionError("Removing edges and vertices must update both endpoints.");
        }
    }

}
