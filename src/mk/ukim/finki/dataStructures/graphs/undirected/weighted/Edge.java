package mk.ukim.finki.dataStructures.graphs.undirected.weighted;

import java.util.Objects;

public class Edge
{
    private int fromVertex, toVertex;
    private int weight;

    public Edge(int from, int to, int weight)
    {
        this.fromVertex = from;
        this.toVertex = to;
        this.weight = weight;
    }

    public int getFrom()
    {
        return this.fromVertex;
    }

    public int getTo()
    {
        return this.toVertex;
    }

    public int getWeight()
    {
        return this.weight;
    }
}
