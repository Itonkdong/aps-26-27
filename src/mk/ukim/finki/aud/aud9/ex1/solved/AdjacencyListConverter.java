package mk.ukim.finki.aud.aud9.ex1.solved;

import mk.ukim.finki.dataStructures.graphs.undirected.unweighted.AdjacencyListGraph;
import mk.ukim.finki.dataStructures.graphs.undirected.unweighted.AdjacencyMatrixGraph;

import java.util.List;

/**
 * <h2>Exercise 1: Convert an Adjacency Matrix to a List</h2>
 *
 * <h3>Description</h3>
 * <p>Given an undirected graph represented by an adjacency matrix, return
 * the same graph represented by adjacency lists. Preserve all vertices and edges,
 * including vertices with no neighbors.</p>
 *
 * <h3>Source</h3>
 * <p>08_Grafovi_Voved.pdf, pages 15–16.</p>
 *
 * @param <T> the vertex label type
 */
public class AdjacencyListConverter<T>
{
    /**
     * Converts the graph into an adjacency list.
     *
     * @param matrix the graph with distinct vertex labels
     * @return an adjacency list representation of the same graph
     */
    public AdjacencyListGraph<T> toAdjacencyList(AdjacencyMatrixGraph<T> matrix)
    {
        AdjacencyListGraph<T> graph = new AdjacencyListGraph<>();

        int vertexCount = matrix.getVertexCount();
        for (int i = 0; i < vertexCount; i++)
        {
            T vertex = matrix.getVertex(i);
            graph.addVertex(vertex);

            List<T> neighbors = matrix.getNeighbors(i);
            for (T neighbor : neighbors)
            {
                graph.addEdge(vertex, neighbor);
            }

        }

        return graph;
    }
}
