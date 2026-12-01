package mk.ukim.finki.dataStructures.tree.tester;

import mk.ukim.finki.dataStructures.tree.SLLTree;
import mk.ukim.finki.dataStructures.tree.Tree;
import java.util.Iterator;
import java.util.NoSuchElementException;

/** Demonstrates general-tree construction, navigation, updates, and removal. */
public class SLLTreeTester
{
    public static void main(String[] args)
    {
        SLLTree<String> tree = new SLLTree<>();
        check(tree.root() == null, "An empty tree has no root");
        tree.makeRoot("Root");
        Tree.Node<String> first = tree.addChild(tree.root(), "First");
        Tree.Node<String> second = tree.addChild(tree.root(), "Second");
        Tree.Node<String> third = tree.addChild(tree.root(), "Third");
        Tree.Node<String> leaf = tree.addChild(first, "Leaf");
        check(tree.parent(leaf) == first, "Child nodes retain their parent");
        check(tree.parent(tree.root()) == null, "The root has no parent");
        check(tree.childCount(tree.root()) == 3, "The root has three children");
        Iterator<String> values = tree.children(tree.root());
        check(values.next().equals("Third") && values.next().equals("Second")
                && values.next().equals("First") && !values.hasNext(), "Children are inserted first");
        try
        {
            values.next();
            throw new AssertionError("An exhausted iterator must throw");
        }
        catch (NoSuchElementException expected) { }
        first.setElement("Renamed");
        check(first.getElement().equals("Renamed"), "Node values can be changed");
        tree.remove(second);
        check(tree.childCount(tree.root()) == 2, "Removing a middle child reconnects siblings");
        tree.remove(third);
        check(tree.root.firstChild == first, "Removing the first child updates the link");
        tree.remove(first);
        check(tree.childCount(tree.root()) == 0, "Removing a subtree detaches its descendants");
        tree.remove(tree.root());
        check(tree.root() == null, "Removing the root empties the tree");
        tree.makeRoot("New root");
        check(tree.root().getElement().equals("New root"), "An empty tree can be reused");
    }

    private static void check(boolean condition, String label)
    {
        if (!condition) { throw new AssertionError(label); }
        System.out.println("PASS: " + label);
    }
}
