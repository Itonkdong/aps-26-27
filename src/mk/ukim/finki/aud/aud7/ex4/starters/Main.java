package mk.ukim.finki.aud.aud7.ex4.starters;

import mk.ukim.finki.dataStructures.binarytree.BNode;
import mk.ukim.finki.dataStructures.binarytree.BTree;

public class Main
{
    public static void main(String[] args)
    {
        runCase(1, "Legacy binary tree", legacyTree(), 5);
        runCase(2, "Empty tree", new BTree<>(), 0);
        runCase(3, "Single node", new BTree<>('X'), 0);
        runCase(4, "Left-only chain", leftChain(), 3);
        runCase(5, "Asymmetric tree with repeated values", asymmetricTree(), 3);
    }

    private static void runCase(int number, String label, BTree<Character> tree, int expected)
    {
        System.out.printf("Case %d: %s%n", number, label);
        try
        {
            int actual = new InternalNodeCounter<Character>().insideNodes(tree.root);
            System.out.printf("  Expected: %d | Actual: %d | %s%n",
                    expected, actual, expected == actual ? "PASS" : "FAIL");
        }
        catch (RuntimeException error)
        {
            System.out.println("  FAIL: " + error);
        }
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
