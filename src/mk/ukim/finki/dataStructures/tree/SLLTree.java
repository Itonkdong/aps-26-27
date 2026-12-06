package mk.ukim.finki.dataStructures.tree;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class SLLTree<E> implements Tree<E>
{

    // SLLNode is the implementation of the Node interface
    public class SLLNode<P> implements Node<P>
    {

        // Holds the links to the needed nodes
        public SLLNode<P> parent, sibling, firstChild;

        // Hold the data
        public P element;

        public SLLNode(P o)
        {
            element = o;
            parent = sibling = firstChild = null;
        }

        public P getElement()
        {
            return element;
        }

        public void setElement(P o)
        {
            element = o;
        }

    }

    public SLLNode<E> root;

    public SLLTree()
    {
        root = null;
    }

    public Node<E> root()
    {
        return root;
    }

    public Tree.Node<E> parent(Tree.Node<E> node)
    {

        return ((SLLNode<E>) node).parent;
    }

    public int childCount(Tree.Node<E> node)
    {
        SLLNode<E> iterator = ((SLLNode<E>) node).firstChild;
        int count = 0;
        while (iterator != null)
        {
            iterator = iterator.sibling;
            count++;
        }
        return count;
    }

    public void makeRoot(E elem)
    {
        root = new SLLNode<E>(elem);
    }

    public Node<E> addChild(Node<E> node, E elem)
    {
        SLLNode<E> addedChild = new SLLNode<E>(elem);
        SLLNode<E> curr = (SLLNode<E>) node;
        addedChild.sibling = curr.firstChild;
        curr.firstChild = addedChild;
        addedChild.parent = curr;
        return addedChild;
    }

    public void remove(Tree.Node<E> node)
    {
        SLLNode<E> curr = (SLLNode<E>) node;

        if (curr.parent == null)
        {
            root = null;
            return;
        }

        if (curr.parent.firstChild == curr)
        {
            // The node is the first child of its parent
            // Reconnect the parent to the next sibling
            curr.parent.firstChild = curr.sibling;
            return;
        }

        // The node is not the first child of its parent
        // Start from the first and search the node in the sibling list
        // and remove it
        SLLNode<E> iterator = curr.parent.firstChild;
        while (iterator.sibling != curr)
        {
            iterator = iterator.sibling;
        }
        iterator.sibling = curr.sibling;
    }

    class SLLTreeIterator<T> implements Iterator<T>
    {

        SLLNode<T> start, current;

        public SLLTreeIterator(SLLNode<T> node)
        {
            start = node;
            current = node;
        }

        public boolean hasNext()
        {
            return (current != null);
        }

        public T next() throws NoSuchElementException
        {
            if (current == null)
            {
                throw new NoSuchElementException();
            }

            SLLNode<T> tmp = current;
            current = current.sibling;
            return tmp.getElement();
        }

        public void remove()
        {
            if (current != null)
            {
                current = current.sibling;
            }
        }
    }

    public Iterator<E> children(Tree.Node<E> node)
    {
        return new SLLTreeIterator<E>(((SLLNode<E>) node).firstChild);
    }

}
