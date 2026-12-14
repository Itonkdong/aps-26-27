package mk.ukim.finki.aud.aud8.ex1.solved;

import mk.ukim.finki.dataStructures.heap.Heap;

/**
 * <h2>Exercise 1: Heap Sort</h2>
 *
 * <h3>Description</h3>
 * <p>Implement the heap sort algorithm using a heap tree.</p>
 *
 * <h3>Input and Result</h3>
 * <p>Sort the values stored in the supplied heap into ascending order.</p>
 *
 * <h3>Source</h3>
 * <p>07_Prebaruvacki_Drva.pdf, pages 13-14.</p>
 *
 * @param <E> the type of elements to sort
 */
public class HeapSorter<E extends Comparable<E>>
{
    /**
     * Sorts the supplied heap's elements in ascending order.
     *
     * @param heap the heap containing the elements to sort
     * @param size the number of elements in the heap
     */
    public void heapSort(Heap<E> heap, int size)
    {
        heap.buildHeap();
        for (int i = 0; i < size; i++)
        {
            E max = heap.getAt(0);
            int lastActive = size - 1 - i;
            heap.setElement(0, heap.getAt(lastActive));
            heap.setElement(lastActive, max);
            heap.adjust(0, size - 1 - i);
        }
    }
}
