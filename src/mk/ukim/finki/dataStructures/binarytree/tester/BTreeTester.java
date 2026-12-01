package mk.ukim.finki.dataStructures.binarytree.tester;

import mk.ukim.finki.dataStructures.binarytree.BNode;
import mk.ukim.finki.dataStructures.binarytree.BTree;

/** Demonstrates binary-tree construction, parent links, and recursive traversals. */
public class BTreeTester
{
    public static void main(String[] args)
    {
        BTree<Integer> tree = new BTree<>();
        check(tree.root == null, "An empty tree has no root");
        tree.makeRoot(2);
        BNode<Integer> left = tree.addChild(tree.root, BNode.LEFT, 1);
        BNode<Integer> right = tree.addChild(tree.root, BNode.RIGHT, 3);
        check(left.parent == tree.root && right.parent == tree.root, "Child nodes retain their parent");
        check(tree.addChild(tree.root, BNode.LEFT, 9) == null && tree.root.left == left,
                "An occupied child position is preserved");
        tree.inorder();
        tree.preorder();
        tree.postorder();
        BNode<Integer> a = new BNode<>(4);
        BNode<Integer> b = new BNode<>(6);
        BNode<Integer> parent = new BNode<>(5, a, b);
        check(parent.left == a && parent.right == b && a.parent == null && b.parent == null,
                "The subtree constructor preserves supplied links without changing child parents");
        tree.makeRoot(10);
        check(tree.root.info == 10 && tree.root.parent == null, "A replacement root has no parent");
    }

    private static void check(boolean condition, String label)
    {
        if (!condition) { throw new AssertionError(label); }
        System.out.println("PASS: " + label);
    }
}
