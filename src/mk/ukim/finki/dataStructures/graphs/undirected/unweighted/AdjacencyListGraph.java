package mk.ukim.finki.dataStructures.graphs.undirected.unweighted;

import java.util.*;
import java.util.Map.Entry;

public class AdjacencyListGraph<T>
{
    private Map<T, Set<T>> adjacencyList;

    public AdjacencyListGraph()
    {
        this.adjacencyList = new HashMap<>();
    }

    // Add a vertex to the graph
    public void addVertex(T vertex)
    {
        if (adjacencyList.containsKey(vertex))
        {
            return;
        }

        adjacencyList.put(vertex, new HashSet<>());
    }

    // Remove a vertex from the graph
    public void removeVertex(T vertex)
    {
        // Remove the vertex from all adjacency lists
        for (Set<T> neighbors : adjacencyList.values())
        {
            neighbors.remove(vertex);
        }
        // Remove the vertex's own entry in the adjacency list
        adjacencyList.remove(vertex);
    }

    // Add an edge to the graph
    public void addEdge(T source, T destination)
    {
        addVertex(source);
        addVertex(destination);

        adjacencyList.get(source).add(destination);
        adjacencyList.get(destination).add(source); // for undirected graph
    }

    // Remove an edge from the graph
    public void removeEdge(T source, T destination)
    {
        if (adjacencyList.containsKey(source))
        {
            adjacencyList.get(source).remove(destination);
        }

        if (adjacencyList.containsKey(destination))
        {
            adjacencyList.get(destination).remove(source); // for undirected graph
        }
    }

    // Get all neighbors of a vertex
    public Set<T> getNeighbors(T vertex)
    {
        return adjacencyList.getOrDefault(vertex, new HashSet<>());
    }

    public void DFS(T startVertex)
    {
        Set<T> visited = new HashSet<>();
        DFSUtil(startVertex, visited);
    }

    private void DFSUtil(T vertex, Set<T> visited)
    {
        if (visited.contains(vertex))
        {
            return;
        }

        // Mark the current node as visited and print it
        System.out.print(vertex + " ");
        visited.add(vertex);

        // Recur for all the vertices adjacent to this vertex
        for (T neighbor : getNeighbors(vertex))
        {
            DFSUtil(neighbor, visited);
        }
    }


    public void DFSNonRecursive(T startVertex)
    {
        Set<T> visited = new HashSet<>();
        Stack<T> stack = new Stack<>();

        stack.push(startVertex);
        while (!stack.isEmpty())
        {
            T vertex = stack.pop();

            if (visited.contains(vertex))
            {
                continue;
            }

            System.out.print(vertex + " ");
            visited.add(vertex);

            for (T neighbor : getNeighbors(vertex))
            {
                stack.push(neighbor);

            }
        }
    }

    public void BFS(T startVertex)
    {
        Set<T> visited = new HashSet<>();
        Queue<T> queue = new LinkedList<>();

        queue.add(startVertex);

        while (!queue.isEmpty())
        {
            T vertex = queue.poll();

            if (visited.contains(vertex))
            {
                continue;
            }

            System.out.print(vertex + " ");
            visited.add(vertex);

            for (T neighbor : getNeighbors(vertex))
            {
                queue.add(neighbor);
            }
        }
    }

    /**
     * Returns the labels of all vertices, including isolated vertices.
     */
    public Set<T> getVertices()
    {
        return new HashSet<>(adjacencyList.keySet());
    }

    @Override
    public String toString()
    {
        String ret = new String();
        for (Entry<T, Set<T>> vertex : adjacencyList.entrySet())
            ret += vertex.getKey() + ": " + vertex.getValue() + "\n";
        return ret;
    }


    public List<T> DFSPath(T startVertex, T endVertex)
    {
        Set<T> visited = new HashSet<>();
        ArrayList<T> path = new ArrayList<>();
        path.add(startVertex);
        return DFSPathUtil(startVertex, visited, path, endVertex);
    }

    private List<T> DFSPathUtil(T vertex, Set<T> visited, List<T> path, T endVertex)
    {

        if (path.contains(endVertex))
        {
            return path;
        }

        if (visited.contains(vertex)) return null;

        visited.add(vertex);

        // Recur for all the vertices adjacent to this vertex
        for (T neighbor : getNeighbors(vertex))
        {

            ArrayList<T> newPath = new ArrayList<>();
            newPath.addAll(path);
            newPath.add(neighbor);

            List<T> result = DFSPathUtil(neighbor, visited, newPath, endVertex);

            if (result != null)
            {
                return result;
            }
        }

        return null;
    }


}
