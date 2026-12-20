package mk.ukim.finki.aud.aud9.ex4.starters;

import java.util.List;

public class Main
{
    public static void main(String[] args)
    {
        runCase(1, new String[]{"######", "# # ##", "# # S#", "# # ##", "# E  #", "######"},
                List.of("2,4", "2,3", "3,3", "4,3", "4,2"));
        runCase(2, new String[]{"####", "#SE#", "####"}, List.of("1,1", "1,2"));
        runCase(3, new String[]{"###", "#S#", "# #", "#E#", "###"}, List.of("1,1", "2,1", "3,1"));
        runCase(4, new String[]{"######", "#S  ##", "## ###", "##  E#", "######"},
                List.of("1,1", "1,2", "2,2", "3,2", "3,3", "3,4"));
        runCase(5, new String[]{"#####", "#E###", "#  ##", "## S#", "#####"},
                List.of("3,3", "3,2", "2,2", "2,1", "1,1"));
    }

    private static void runCase(int number, String[] rows, List<String> expected)
    {
        System.out.printf("Case %d: Maze%n", number);
        for (String row : rows)
        {
            System.out.println("  " + row);
        }
        try
        {
            List<String> actual = new Maze().findPath(rows);
            System.out.printf("  Expected: %s | Actual: %s | %s%n", expected, actual,
                    expected.equals(actual) ? "PASS" : "FAIL");
        }
        catch (RuntimeException error)
        {
            System.out.println("  FAIL: " + error);
        }
    }
}
