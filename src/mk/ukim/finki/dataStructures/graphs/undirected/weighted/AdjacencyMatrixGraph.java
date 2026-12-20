package mk.ukim.finki.dataStructures.graphs.undirected.weighted;

import java.util.*;

public class AdjacencyMatrixGraph<T>
{
    private int numVertices;
    private int[][] matrix;
    private T[] vertices;

    @SuppressWarnings("unchecked")
    public AdjacencyMatrixGraph(int numVertices)
    {
        this.numVertices = numVertices;
        matrix = new int[numVertices][numVertices];
        for (int i = 0; i < numVertices; i++)
        {
            for (int j = 0; j < numVertices; j++)
            {
                matrix[i][j] = 0;
            }
        }
        vertices = (T[]) new Object[numVertices];
    }

    public void addVertex(int index, T data)
    {
        vertices[index] = data;
    }

    public T getVertex(int index)
    {
        return vertices[index];
    }

    public void addEdge(int source, int destination, int weight)
    {
        matrix[source][destination] = weight;
        matrix[destination][source] = weight; // For undirected graph
    }

    public boolean isEdge(int source, int destination)
    {
        return matrix[source][destination] != 0;
    }


    public void removeEdge(int source, int destination)
    {
        matrix[source][destination] = 0;
        matrix[destination][source] = 0; // For undirected graph
    }

    @SuppressWarnings("unchecked")
    public void removeVertex(int vertexIndex)
    {
        if (vertexIndex < 0 || vertexIndex >= numVertices)
        {
            throw new IndexOutOfBoundsException("Vertex index out of bounds!");
        }
        int[][] newMatrix = new int[numVertices - 1][numVertices - 1];
        T[] newVertices = (T[]) new Object[numVertices - 1];
        // Copy the vertices and matrix excluding the given vertex
        int ni = 0;
        for (int i = 0; i < numVertices; i++)
        {
            if (i == vertexIndex)
            {
                continue;
            }

            int nj = 0;
            for (int j = 0; j < numVertices; j++)
            {
                if (j == vertexIndex)
                {
                    continue;
                }

                newMatrix[ni][nj] = matrix[i][j];
                nj++;
            }
            newVertices[ni] = vertices[i];
            ni++;
        }
        // Replace the old matrix and vertices with the new ones
        matrix = newMatrix;
        vertices = newVertices;
        numVertices--;
    }

    public List<T> getNeighbors(int vertexIndex)
    {
        List<T> neighbors = new ArrayList<>();
        for (int i = 0; i < matrix[vertexIndex].length; i++)
        {
            if (matrix[vertexIndex][i] != 0)
            {
                neighbors.add(vertices[i]);
            }
        }
        return neighbors;
    }

    /**
     * Returns the matrix edges, with both orientations of each undirected road.
     */
    public List<Edge> getAllEdges()
    {
        List<Edge> edges = new ArrayList<>();

        for (int i = 0; i < numVertices; i++)
        {
            for (int j = 0; j < numVertices; j++)
            {
                if (isEdge(i, j))
                {
                    edges.add(new Edge(i, j, matrix[i][j]));
                }
            }
        }

        return edges;
    }

    private void union(int componentFromU, int componentFromV, int[] components)
    {
        int findWhat, replaceWith;
        if (componentFromU < componentFromV)
        {
            findWhat = components[componentFromV];
            replaceWith = components[componentFromU];
        }
        else
        {
            findWhat = components[componentFromU];
            replaceWith = components[componentFromV];
        }

        for (int i = 0; i < components.length; i++)
        {
            if (components[i] == findWhat)
            {
                components[i] = replaceWith;
            }
        }
    }

    public List<Edge> kruskal()
    {
        List<Edge> mstEdges = new ArrayList<>();
        List<Edge> allEdges = getAllEdges();

        allEdges.sort(Comparator.comparingInt(Edge::getWeight));

        int[] components = new int[numVertices];

        for (int componentIndex = 0; componentIndex < numVertices; componentIndex++)
            components[componentIndex] = componentIndex;

        for (Edge e : allEdges)
        {
            if (components[e.getFrom()] != components[e.getTo()])
            {
                mstEdges.add(e);

                union(e.getFrom(), e.getTo(), components);
            }
        }

        return mstEdges;
    }

    public List<Edge> kruskalWithStartingEdges(int[][] startingEdges)
    {
        List<Edge> mstEdges = new ArrayList<>();
        List<Edge> allEdges = getAllEdges();

        allEdges.sort(Comparator.comparingInt(Edge::getWeight));

        int[] components = new int[numVertices];

        for (int componentIndex = 0; componentIndex < numVertices; componentIndex++)
            components[componentIndex] = componentIndex;

        int index = startingEdges.length - 1;
        ArrayList<Edge> startingEdgesList = new ArrayList<>();

        while (index >= 0)
        {
            for (Edge edge : allEdges)
            {
                int[] startingEdge = startingEdges[index];
                int from = startingEdge[0];
                int to = startingEdge[1];
                if (edge.getFrom() == from && edge.getTo() == to)
                {
                    startingEdgesList.add(edge);
                }
            }
            index --;
        }

        for (Edge startingEdge : startingEdgesList)
        {
//            mstEdges.add(startingEdge);
            allEdges.remove(startingEdge);
            union(startingEdge.getFrom(), startingEdge.getTo(), components);
        }


        for (Edge e : allEdges)
        {
            if (components[e.getFrom()] != components[e.getTo()])
            {
                mstEdges.add(e);

                union(e.getFrom(), e.getTo(), components);
            }
        }

        return mstEdges;
    }

    public List<Edge> prim(int startVertexIndex)
    {
        List<Edge> mstEdges = new ArrayList<>();
        Queue<Edge> q = new PriorityQueue<>(Comparator.comparingInt(Edge::getWeight));

        boolean included[] = new boolean[numVertices];

        for (int i = 0; i < numVertices; i++)
        {
            included[i] = false;
        }

        included[startVertexIndex] = true;

        for (int i = 0; i < numVertices; i++)
        {
            if (isEdge(startVertexIndex, i))
            {
                q.add(new Edge(startVertexIndex, i, matrix[startVertexIndex][i]));
            }
        }

        while (!q.isEmpty())
        {
            Edge e = q.poll();

            if (!included[e.getTo()])
            {
                included[e.getTo()] = true;
                mstEdges.add(e);
                for (int i = 0; i < numVertices; i++)
                {
                    if (!included[i] && isEdge(e.getTo(), i))
                    {
                        q.add(new Edge(e.getTo(), i, matrix[e.getTo()][i]));
                    }
                }
            }
        }

        return mstEdges;
    }

    /**
     * Returns the number of vertices currently in the matrix.
     */
    public int getVertexCount()
    {
        return numVertices;
    }

    @Override
    public String toString()
    {
        String ret = "  ";
        for (int i = 0; i < numVertices; i++)
            ret += vertices[i] + " ";
        ret += "\n";
        for (int i = 0; i < numVertices; i++)
        {
            ret += vertices[i] + " ";
            for (int j = 0; j < numVertices; j++)
                ret += matrix[i][j] + " ";
            ret += "\n";
        }
        return ret;
    }

}
