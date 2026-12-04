package mk.ukim.finki.dataStructures.tree;

import java.util.Iterator;

public interface Tree<E> {

	 Tree.Node<E> root();

	 Tree.Node<E> parent(Tree.Node<E> node);

	 int childCount(Tree.Node<E> node);

	 void makeRoot(E elem);

	 Tree.Node<E> addChild(Tree.Node<E> node, E elem);

	 void remove(Tree.Node<E> node);

	 Iterator<E> children(Tree.Node<E> node);


	// //////Inner interface for tree nodes ////////
	public interface Node<E> {

		public E getElement();

		public void setElement(E elem);

	}
}
