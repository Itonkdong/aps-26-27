package mk.ukim.finki.aud.aud7.ex7.starters;

import mk.ukim.finki.dataStructures.binarytree.BNode;
import mk.ukim.finki.dataStructures.binarytree.BTree;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Main
{
    public static void main(String[] args)
    {
        runCase(1, "Legacy binary tree", legacyTree(), "F(G(I(J(#,#),H(#,#)),#),D(E(#,#),B(C(#,#),A(#,#))))");
        runCase(2, "Empty tree", new BTree<>(), "#");
        runCase(3, "Single node", new BTree<>('X'), "X(#,#)");
        runCase(4, "Left-only chain", leftChain(), "D(#,C(#,B(#,A(#,#))))");
        runCase(5, "Asymmetric tree with repeated values", asymmetricTree(), "F(G(#,H(F(#,#),#)),F(#,#))");
    }

    private static void runCase(int number, String label, BTree<Character> tree, String expected)
    {
        System.out.printf("Case %d: %s (# means no child)%n", number, label);
        Map<BNode<Character>, List<BNode<Character>>> original = snapshot(tree.root);
        BNode<Character> originalRoot = tree.root;
        try
        {
            new TreeMirror<Character>().mirror(tree.root);
            boolean linksCorrect = tree.root == originalRoot;
            for (var entry : original.entrySet())
            {
                BNode<Character> node = entry.getKey();
                List<BNode<Character>> links = entry.getValue();
                linksCorrect &= node.left == links.get(1) && node.right == links.get(0)
                        && node.parent == links.get(2);
            }
            String actual = shape(tree.root, Collections.newSetFromMap(new IdentityHashMap<>()));
            System.out.printf("  Expected: %s%n  Actual:   %s%n  Original nodes mirrored: %s | %s%n",
                    expected, actual, linksCorrect, expected.equals(actual) && linksCorrect ? "PASS" : "FAIL");
        }
        catch (RuntimeException error)
        {
            System.out.println("  FAIL: " + error);
        }
    }

    private static Map<BNode<Character>, List<BNode<Character>>> snapshot(BNode<Character> root)
    {
        Map<BNode<Character>, List<BNode<Character>>> result = new IdentityHashMap<>();
        List<BNode<Character>> pending = new ArrayList<>();
        if (root != null) { pending.add(root); }
        for (int i = 0; i < pending.size(); i++)
        {
            BNode<Character> node = pending.get(i);
            result.put(node, Arrays.asList(node.left, node.right, node.parent));
            if (node.left != null) { pending.add(node.left); }
            if (node.right != null) { pending.add(node.right); }
        }
        return result;
    }

    private static String shape(BNode<Character> node, Set<BNode<Character>> visited)
    {
        if (node == null) { return "#"; }
        if (!visited.add(node)) { return "<repeated node>"; }
        return node.info + "(" + shape(node.left, visited) + "," + shape(node.right, visited) + ")";
    }

    private static BTree<Character> legacyTree()
    {
        BTree<Character> tree = new BTree<>('F');
        BNode<Character> d = tree.addChild(tree.root, BNode.LEFT, 'D');
        BNode<Character> b = tree.addChild(d, BNode.LEFT, 'B');
        tree.addChild(b, BNode.LEFT, 'A');
        tree.addChild(b, BNode.RIGHT, 'C');
        tree.addChild(d, BNode.RIGHT, 'E');
        BNode<Character> g = tree.addChild(tree.root, BNode.RIGHT, 'G');
        BNode<Character> i = tree.addChild(g, BNode.RIGHT, 'I');
        tree.addChild(i, BNode.LEFT, 'H');
        tree.addChild(i, BNode.RIGHT, 'J');
        return tree;
    }

    private static BTree<Character> leftChain()
    {
        BTree<Character> tree = new BTree<>('D');
        BNode<Character> c = tree.addChild(tree.root, BNode.LEFT, 'C');
        BNode<Character> b = tree.addChild(c, BNode.LEFT, 'B');
        tree.addChild(b, BNode.LEFT, 'A');
        return tree;
    }

    private static BTree<Character> asymmetricTree()
    {
        BTree<Character> tree = new BTree<>('F');
        tree.addChild(tree.root, BNode.LEFT, 'F');
        BNode<Character> g = tree.addChild(tree.root, BNode.RIGHT, 'G');
        BNode<Character> h = tree.addChild(g, BNode.LEFT, 'H');
        tree.addChild(h, BNode.RIGHT, 'F');
        return tree;
    }
}
