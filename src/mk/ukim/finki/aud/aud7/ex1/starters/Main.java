package mk.ukim.finki.aud.aud7.ex1.starters;

import mk.ukim.finki.dataStructures.tree.SLLTree;
import mk.ukim.finki.dataStructures.tree.Tree;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class Main
{
    public static void main(String[] args)
    {
        runCase(1, "Legacy directory tree", directoryTree(), "C:\n Windows\n  Media\n Users\n  Public\n  Darko\n   My Pictures\n   My Documents\n   Downloads\n   Desktop\n Program files\n  Nodepad++\n   notepad++.exe\n   readme.txt\n   langs.xml\n  CodeBlocks\n   codeblocks.exe\n   codeblocks.dll\n");
        runCase(2, "Empty tree", new SLLTree<>(), "");
        runCase(3, "Single node", singleNode(), "Only\n");
        runCase(4, "Chain", chain(), "Root\n Child\n  Grandchild\n   Leaf\n");
        runCase(5, "Branch with three children", wideSubtree(), "Root\n Branch\n  C\n  B\n  A\n");
    }

    private static void runCase(int number, String label, SLLTree<String> tree, String expected)
    {
        System.out.printf("Case %d: %s%n", number, label);
        System.out.println("Expected:\n" + expected);
        try
        {
            String actual = captureOutput(() -> new TreePrinter<String>().printTree(tree));
            System.out.println("Actual:\n" + actual);
            System.out.println(expected.equals(actual) ? "PASS" : "FAIL");
        }
        catch (RuntimeException error)
        {
            System.out.println("FAIL: " + error);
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

    private static SLLTree<String> directoryTree()
    {
        SLLTree<String> tree = new SLLTree<>();
        tree.makeRoot("C:");
        Tree.Node<String> programs = tree.addChild(tree.root(), "Program files");
        Tree.Node<String> codeBlocks = tree.addChild(programs, "CodeBlocks");
        tree.addChild(codeBlocks, "codeblocks.dll");
        tree.addChild(codeBlocks, "codeblocks.exe");
        Tree.Node<String> editor = tree.addChild(programs, "Nodepad++");
        tree.addChild(editor, "langs.xml");
        tree.addChild(editor, "readme.txt");
        tree.addChild(editor, "notepad++.exe");
        Tree.Node<String> users = tree.addChild(tree.root(), "Users");
        Tree.Node<String> darko = tree.addChild(users, "Darko");
        tree.addChild(darko, "Desktop");
        tree.addChild(darko, "Downloads");
        tree.addChild(darko, "My Documents");
        tree.addChild(darko, "My Pictures");
        tree.addChild(users, "Public");
        Tree.Node<String> windows = tree.addChild(tree.root(), "Windows");
        tree.addChild(windows, "Media");
        return tree;
    }

    private static SLLTree<String> singleNode()
    {
        SLLTree<String> tree = new SLLTree<>();
        tree.makeRoot("Only");
        return tree;
    }

    private static SLLTree<String> chain()
    {
        SLLTree<String> tree = new SLLTree<>();
        tree.makeRoot("Root");
        Tree.Node<String> child = tree.addChild(tree.root(), "Child");
        Tree.Node<String> grandchild = tree.addChild(child, "Grandchild");
        tree.addChild(grandchild, "Leaf");
        return tree;
    }

    private static SLLTree<String> wideSubtree()
    {
        SLLTree<String> tree = new SLLTree<>();
        tree.makeRoot("Root");
        Tree.Node<String> branch = tree.addChild(tree.root(), "Branch");
        tree.addChild(branch, "A");
        tree.addChild(branch, "B");
        tree.addChild(branch, "C");
        return tree;
    }
}
