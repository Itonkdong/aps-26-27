package mk.ukim.finki.dataStructures.graphs.undirected.unweighted.tester;

import mk.ukim.finki.dataStructures.graphs.undirected.unweighted.AdjacencyMatrixGraph;

import java.util.List;

public class AdjacencyMatrixGraphTester
{
    public static void main(String[] args)
    {
        AdjacencyMatrixGraph<Character> graph = new AdjacencyMatrixGraph<>(4);
        for (int i = 0; i < 4; i++) {
            graph.addVertex(i, (char) ('A' + i));
        }
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        System.out.print(graph);
        graph.removeEdge(0, 1);
        graph.removeVertex(1);
        if (graph.getVertexCount() != 3 || graph.getVertex(1) != 'C'
                || !graph.isEdge(1, 0) || !graph.getNeighbors(0).equals(List.of('C'))
                || !graph.getNeighbors(2).isEmpty()) {
            throw new AssertionError("The matrix must stay consistent after removals.");
        }
        System.out.print(graph);
    }

}
