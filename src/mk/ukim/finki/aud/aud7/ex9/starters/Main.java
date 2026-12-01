package mk.ukim.finki.aud.aud7.ex9.starters;

import mk.ukim.finki.dataStructures.binarytree.BNode;
import mk.ukim.finki.dataStructures.binarytree.BTree;

public class Main
{
    public static void main(String[] args)
    {
        BTree<String> tree = legacyTree();
        runCase(1, tree.root.left.right, "<Parent> <Left> <Left_Right>");
        runCase(2, tree.root.right.left, "<Parent> <Right> <Right_Left>");
        runCase(3, tree.root, "<Parent>");
        runCase(4, new BTree<>("Only").root, "<Only>");
        BTree<String> chain = new BTree<>("Root");
        BNode<String> child = chain.addChild(chain.root, BNode.RIGHT, "Child");
        BNode<String> grandchild = chain.addChild(child, BNode.LEFT, "Grandchild");
        BNode<String> leaf = chain.addChild(grandchild, BNode.RIGHT, "Leaf");
        runCase(5, leaf, "<Root> <Child> <Grandchild> <Leaf>");
    }

    private static void runCase(int number, BNode<String> node, String expected)
    {
        System.out.printf("Case %d: Selected node %s%n", number, node.info);
        try
        {
            String actual = new RootToNodePath<String>().pathToRoot(node);
            boolean passed = actual != null && expected.equals(actual.trim().replaceAll("\\s+", " "));
            System.out.printf("  Expected: %s | Actual: %s | %s%n",
                    expected, actual, passed ? "PASS" : "FAIL");
        }
        catch (RuntimeException error)
        {
            System.out.println("  FAIL: " + error);
        }
    }

    private static BTree<String> legacyTree()
    {
        BTree<String> tree = new BTree<>("Parent");
        BNode<String> left = tree.addChild(tree.root, BNode.LEFT, "Left");
        BNode<String> right = tree.addChild(tree.root, BNode.RIGHT, "Right");
        tree.addChild(left, BNode.LEFT, "Left_Left");
        tree.addChild(left, BNode.RIGHT, "Left_Right");
        tree.addChild(right, BNode.LEFT, "Right_Left");
        tree.addChild(right, BNode.RIGHT, "Right_Right");
        return tree;
    }
}
