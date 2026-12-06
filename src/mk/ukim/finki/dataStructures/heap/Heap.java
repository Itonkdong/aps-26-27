package mk.ukim.finki.dataStructures.heap;

import java.util.Comparator;

public class Heap<E extends Comparable<E>>
{

    private final E[] elements;

    private final Comparator<? super E> comparator;

    public Heap(int size)
    {
        this(size, null);
    }

    @SuppressWarnings("unchecked")
    public Heap(int size, Comparator<? super E> comparator)
    {
        elements = (E[]) new Comparable[size];
        this.comparator = comparator;
    }

    private int compare(E k1, E k2)
    {
        return (comparator == null ? k1.compareTo(k2) : comparator.compare(k1, k2));
    }


    public E getAt(int i)
    {
        return elements[i];
    }


    public void setElement(int index, E elem)
    {
        elements[index] = elem;
    }

    public int getParent(int i)
    {
        if (i == 0) return -1;

        return (i - 1) / 2;
    }

    public int getLeft(int i)
    {
        return 2 * i + 1;
    }

    public int getRight(int i)
    {
        return 2 * i + 2;
    }

    public void swap(int i, int j)
    {
        E tmp = elements[i];
        elements[i] = elements[j];
        elements[j] = tmp;
    }

    public void adjust(int i, int n)
    {

        while (i < n)
        {

            int left = getLeft(i);
            int right = getRight(i);
            int largest = i;

            if ((left < n) && (compare(elements[left], elements[largest]) > 0))
            {
                largest = left;
            }

            if ((right < n) && (compare(elements[right], elements[largest]) > 0))
            {
                largest = right;
            }

            if (largest == i)
                break;

            swap(i, largest);
            i = largest;

        }

    }

    public void buildHeap()
    {
        for (int i = elements.length / 2 - 1; i >= 0; i--)
        {
            adjust(i, elements.length);
        }
    }

}
