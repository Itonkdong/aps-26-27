package mk.ukim.finki.dataStructures.binarytree;

public class BTree<E>
{

    public BNode<E> root;

    public BTree()
    {
        root = null;
    }

    public BTree(E info)
    {
        root = new BNode<E>(info);
    }

    public void makeRoot(E elem)
    {
        root = new BNode<E>(elem);
    }

    public BNode<E> addChild(BNode<E> node, int where, E elem)
    {

        BNode<E> addedNode = new BNode<E>(elem, node);

        if (where == BNode.LEFT)
        {
            // A child already exists at this position.
            if (node.left != null)
            {
                return null;
            }
            node.left = addedNode;
            return addedNode;
        }

        if (where == BNode.RIGHT)
        {
            // A child already exists at this position.
            if (node.right != null)
            {
                return null;
            }
            node.right = addedNode;
            return addedNode;
        }

        return null;
    }

    public void inorder()
    {
        System.out.print("INORDER: ");
        inorderR(root);
        System.out.println();
    }

    public void inorderR(BNode<E> n)
    {
        if (n != null)
        {
            inorderR(n.left);
            System.out.print(n.info.toString() + " ");
            inorderR(n.right);
        }
    }

    public void preorder()
    {
        System.out.print("PREORDER: ");
        preorderR(root);
        System.out.println();
    }

    public void preorderR(BNode<E> n)
    {
        if (n != null)
        {
            System.out.print(n.info.toString() + " ");
            preorderR(n.left);
            preorderR(n.right);
        }
    }

    public void postorder()
    {
        System.out.print("POSTORDER: ");
        postorderR(root);
        System.out.println();
    }

    public void postorderR(BNode<E> n)
    {
        if (n != null)
        {
            postorderR(n.left);
            postorderR(n.right);
            System.out.print(n.info.toString() + " ");
        }
    }

}
