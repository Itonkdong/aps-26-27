package mk.ukim.finki.dataStructures.binarytree;

public class BNode<E>
{

    public E info;
    public BNode<E> left;
    public BNode<E> right;

    public static int LEFT = 1;
    public static int RIGHT = 2;

    public BNode<E> parent;

    //When the new node is the root
    public BNode(E info)
    {
        this.parent = null;
        this.info = info;
        left = null;
        right = null;
    }

    // Creates a node with a parent and no children.
    public BNode(E info, BNode<E> parent)
    {
        this.parent = parent;
        this.info = info;
        left = null;
        right = null;
    }

    // Creates a node with the supplied left and right child references.
    public BNode(E info, BNode<E> left, BNode<E> right)
    {
        this.info = info;
        this.left = left;
        this.right = right;
    }

    @Override
    public String toString()
    {
        return info.toString();
    }
}
