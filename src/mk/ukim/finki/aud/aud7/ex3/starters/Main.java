package mk.ukim.finki.aud.aud7.ex3.starters;

import mk.ukim.finki.dataStructures.binarytree.BNode;
import mk.ukim.finki.dataStructures.binarytree.BTree;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class Main
{
    public static void main(String[] args)
    {
        runCase(1, "Legacy binary tree", legacyTree(), "A B C D E F G H I J", "F D B A C E G I H J", "A C B E D H J I G F");
        runCase(2, "Empty tree", new BTree<>(), "", "", "");
        runCase(3, "Single node", new BTree<>('X'), "X", "X", "X");
        runCase(4, "Left-only chain", leftChain(), "A B C D", "D C B A", "A B C D");
        runCase(5, "Asymmetric tree with repeated values", asymmetricTree(), "F F H F G", "F F G H F", "F F H G F");
    }

    private static void runCase(int number, String label, BTree<Character> tree,
                                String inorder, String preorder, String postorder)
    {
        System.out.printf("Case %d: %s%n", number, label);
        NonRecursiveTraversals<Character> exercise = new NonRecursiveTraversals<>();
        check("Inorder", inorder, () -> exercise.inorderNonRecursive(tree.root));
        check("Preorder", preorder, () -> exercise.preorderNonRecursive(tree.root));
        check("Postorder", postorder, () -> exercise.postorderNonRecursive(tree.root));
    }

    private static void check(String label, String expected, Runnable action)
    {
        try
        {
            String actual = captureOutput(action).trim().replaceAll("\\s+", " ");
            System.out.printf("  %s | Expected: [%s] | Actual: [%s] | %s%n",
                    label, expected, actual, expected.equals(actual) ? "PASS" : "FAIL");
        }
        catch (RuntimeException error)
        {
            System.out.println("  " + label + " | FAIL: " + error);
        }
    }

    private static String captureOutput(Runnable action)
    {
        PrintStream original = System.out;
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream captured = new PrintStream(bytes, true, StandardCharsets.UTF_8))
        {
            System.setOut(captured);
            action.run();
        }
        finally
        {
            System.setOut(original);
        }
        return bytes.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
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
