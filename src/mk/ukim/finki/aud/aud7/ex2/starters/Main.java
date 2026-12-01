package mk.ukim.finki.aud.aud7.ex2.starters;

import mk.ukim.finki.dataStructures.tree.SLLTree;
import mk.ukim.finki.dataStructures.tree.Tree;

public class Main
{
    public static void main(String[] args)
    {
        runCase(1, "Legacy directory tree", directoryTree(), 4);
        runCase(2, "Empty tree", new SLLTree<>(), 0);
        runCase(3, "Single node", singleNode(), 0);
        runCase(4, "Chain", chain(), 1);
        runCase(5, "Maximum degree below the root", wideSubtree(), 3);
    }

    private static void runCase(int number, String label, SLLTree<String> tree, int expected)
    {
        System.out.printf("Case %d: %s%n", number, label);
        try
        {
            int actual = new TreeDegree<String>().countMaxChildren(tree);
            System.out.printf("  Expected: %d | Actual: %d | %s%n",
                    expected, actual, expected == actual ? "PASS" : "FAIL");
        }
        catch (RuntimeException error)
        {
            System.out.println("  FAIL: " + error);
        }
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
