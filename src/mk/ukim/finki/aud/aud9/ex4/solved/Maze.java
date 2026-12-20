package mk.ukim.finki.aud.aud9.ex4.solved;

import mk.ukim.finki.dataStructures.graphs.undirected.unweighted.AdjacencyListGraph;

import java.util.Arrays;
import java.util.List;

/**
 * <h2>Exercise 4: Find a Path Through a Maze</h2>
 *
 * <h3>Description</h3>
 * <p>Build a graph for a perfect maze, where there is a unique path between
 * any two open cells. Use depth-first traversal to find the route from
 * the starting cell to the exit.</p>
 *
 * <h3>Input and Result</h3>
 * <p>The maze is given as rows of equal length and is surrounded on all four
 * sides by {@code #} walls. A space is an open cell, {@code S} is the start,
 * and {@code E} is the exit.
 * Movement is allowed between open cells sharing a side. List the route in
 * order from {@code S} to {@code E}, including both endpoints. Use zero-based
 * {@code row,column} coordinates.</p>
 *
 * <h3>Source</h3>
 * <p>08_Grafovi_Voved.pdf, pages 59–67.</p>
 */
public class Maze
{
    /**
     * Finds the route through the maze.
     *
     * @param rows the maze rows, including the start and exit markers
     * @return the cell coordinates from start to exit
     */
    public List<String> findPath(String[] rows)
    {
        AdjacencyListGraph<String> graph = new AdjacencyListGraph<>();
        String start = "";
        String end = "";

        for (int i = 0; i < rows.length; i++)
        {
            String[] cells = rows[i].split("");
            for (int j = 0; j < cells.length; j++)
            {
                if (cells[j].equals("#")) continue;

                String cell = getRepresentation(cells[j], i, j);

                if (cell.equals("S"))
                {
                    start = getRepresentation(" ", i, j);
                }

                if (cell.equals("E"))
                {
                    end = getRepresentation(" ", i, j);
                }

                String leftCell = getRepresentation(cells[j - 1], i, j - 1);
                String rightCell = getRepresentation(cells[j + 1], i, j + 1);
                String upCell = getRepresentation(rows[i - 1].split("")[j], i - 1, j);
                String downCell = getRepresentation(rows[i + 1].split("")[j], i + 1, j);


                for (String neighbourCell : Arrays.asList(leftCell, rightCell, upCell, downCell))
                {
                    if (neighbourCell == null)
                    {
                        continue;
                    }

                    graph.addEdge(cell, neighbourCell);
                }
            }
        }

        List<String> path = graph.DFSPath("S", "E");

        path.removeFirst();
        path.addFirst(start);
        path.removeLast();
        path.addLast(end);

        return path;
    }

    public String getRepresentation(String cell, int i, int j)
    {
        if (cell.equals("#")) return null;

        if (cell.equals("S") || cell.equals("E"))
        {
            return cell;
        }

        return String.format("%d,%d", i, j);
    }
}
