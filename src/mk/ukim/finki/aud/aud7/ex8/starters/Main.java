package mk.ukim.finki.aud.aud7.ex8.starters;

import mk.ukim.finki.dataStructures.tree.SLLTree;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;

public class Main
{
    public static void main(String[] args)
    {
        runCase(1, "Koren", new String[][]{{"Koren","Jazol1"}, {"Koren","Jazol2"}, {"Jazol1","Jazol3"}, {"Jazol3","Jazol4"}, {"Jazol2","Jazol5"}, {"Koren","Jazol6"}},
                "Koren:[Jazol6, Jazol2, Jazol1]; Jazol6:[]; Jazol2:[Jazol5]; Jazol1:[Jazol3]; Jazol5:[]; Jazol3:[Jazol4]; Jazol4:[]");
        runCase(2, "Koren", new String[][]{{"Koren","A"}, {"Koren","B"}, {"A","C"}, {"B","D"}, {"A","E"}, {"C","F"}},
                "Koren:[B, A]; B:[D]; A:[E, C]; D:[]; E:[]; C:[F]; F:[]");
        runCase(3, "Only", new String[][]{},
                "Only:[]");
        runCase(4, "Root", new String[][]{{"Root","Child"}, {"Child","Grandchild"}, {"Grandchild","Leaf"}},
                "Root:[Child]; Child:[Grandchild]; Grandchild:[Leaf]; Leaf:[]");
        runCase(5, "Root", new String[][]{{"Root","A"}, {"Root","B"}, {"Root","C"}},
                "Root:[C, B, A]; C:[]; B:[]; A:[]");
    }

    private static void runCase(int number, String rootName, String[][] pairs, String expected)
    {
        System.out.printf("Case %d: Root %s, parent-child pairs %s%n", number, rootName, Arrays.deepToString(pairs));
        try
        {
            SLLTree<String> tree = new NamedTreeBuilder().build(rootName, pairs);
            String actual = describe(tree, pairs.length + 1);
            System.out.printf("  Expected: %s%n  Actual:   %s%n  %s%n",
                    expected, actual, expected.equals(actual) ? "PASS" : "FAIL");
        }
        catch (RuntimeException error)
        {
            System.out.println("  FAIL: " + error);
        }
    }

    private static String describe(SLLTree<String> tree, int expectedNodes)
    {
        if (tree == null || tree.root() == null) { return "<no tree>"; }
        if (tree.parent(tree.root()) != null) { return "<invalid root parent>"; }
        List<SLLTree<String>.SLLNode<String>> nodes = new ArrayList<>();
        Set<SLLTree<String>.SLLNode<String>> visited = Collections.newSetFromMap(new IdentityHashMap<>());
        nodes.add(tree.root);
        visited.add(tree.root);
        List<String> rows = new ArrayList<>();
        for (int i = 0; i < nodes.size(); i++)
        {
            SLLTree<String>.SLLNode<String> node = nodes.get(i);
            List<String> names = new ArrayList<>();
            for (SLLTree<String>.SLLNode<String> child = node.firstChild;
                 child != null; child = child.sibling)
            {
                if (!visited.add(child) || visited.size() > expectedNodes) { return "<invalid tree links>"; }
                if (tree.parent(child) != node) { return "<invalid child parent>"; }
                nodes.add(child);
                names.add(child.getElement());
            }
            if (tree.childCount(node) != names.size()) { return "<invalid child count>"; }
            rows.add(node.getElement() + ":" + names);
        }
        if (nodes.size() != expectedNodes) { return "<wrong node count>"; }
        return String.join("; ", rows);
    }
}
