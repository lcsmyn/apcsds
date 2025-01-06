/**
 * The HeapUtil class provides functionality for doing operations on heaps, such as
 * heapifying, building the heap structure from a random list, removing and inserting
 * elements, and heapsorting.  It requires the definition of a private field heapSize,
 * which is the size of the heap the HeapUtil class is operating on.
 * @author Lucas Yuan
 * @version December 10th, 2024
 */
public class HeapUtil {
    private int heapSize;

    /**
     * Default constructor that sets heapSize to 0.
     */
    public HeapUtil()
    {
        heapSize = 0;
    }

    /**
     * Constructor that takes in the size of the heap.
     * @param myHeapSize the size of the heap
     */
    public HeapUtil(int myHeapSize)
    {
        heapSize = myHeapSize;
    }

    /**
     * The heapify algorithm.  Based on a heap and the index of an element
     * in that heap, it heapifies down from that element.  First it finds the
     * child nodes of the element at the given index.  If it has two children,
     * the method finds the smallest of these and puts it at the root.  Then,
     * it recursively evaluates heapify on the resulting children nodes.  If
     * the element at the index has one child, then the only possibility is 
     * that its child is the last element in the heap.  Then the method swaps
     * the two if the child is smaller than its parent.  If the element at the
     * index has no children, the method terminates.
     * @param heap the heap to heapify
     * @param index the index at which to start the heapify algorithm
     */
    public void heapify(Comparable[] heap, int index)
    {
        int leftIndex = 2*index;
        int rightIndex = 2*index + 1;
        Comparable parent = heap[index];
        if (leftIndex < heapSize+1 && rightIndex < heapSize+1)
        {
            Comparable left = heap[leftIndex];
            Comparable right = heap[rightIndex];

            if (parent.compareTo(left) >= 0 || parent.compareTo(right) >= 0)
            {
                if (left.compareTo(right) >= 0)
                {
                    heap[index] = right;
                    heap[rightIndex] = parent;
                }
                else
                {
                    heap[index] = left;
                    heap[leftIndex] = parent;
                }
            }

            heapify(heap, leftIndex);
            heapify(heap, rightIndex);
        }
        else if (leftIndex == heapSize)
        {
            Comparable left = heap[leftIndex];
            if (parent.compareTo(left) > 0)
            {
                heap[leftIndex] = parent;
                heap[index] = left;
            }
        }
    }

    /**
     * The buildHeap method constructs an array satisfying the heap
     * data structure properties from an arbitrarily sorted array.
     * It simply calls heapify on all non-leaf elements of the array
     * from bottom to top.  This allows the smallest elements to rise
     * to the top and makes sure there is no violation of the heap property.
     * If doing some heapifies resulted in a violation of the heap property,
     * the heap would be fixed because heapify would be called again.
     * @param heap the array to be built into a heap
     */
    public void buildHeap(Comparable[] heap)
    {
        for (int i = (heapSize+1)/2; i > 0; i--)
        {
            heapify(heap, i);
        }
    }

    /**
     * Removes an element from an array satisfying the heap data structure.
     * It copies the value of the last element to the root, decrements heapSize
     * to get rid of the last node, and then builds the heap again to make sure 
     * that it still satisfies the heap property.
     * @param heap the heap for which the root is to be removed
     * @return the original value of the root node
     */
    public Comparable remove(Comparable[] heap)
    {
        Comparable rootVal = heap[1];
        Comparable lastVal = heap[heapSize];

        heap[1] = lastVal;
        heapSize--;

        buildHeap(heap);

        return rootVal;
    }

    /**
     * The insert method inserts an element into an array satisfying the
     * heap properties.  It does this by creating a new array and copying 
     * all values in while placing the new value at the end.  Then it
     * build this new heap to make sure it still satisfies the heap
     * properties.  It also increments heapSize to account for the extra
     * element.
     * @param heap the heap for which an element is to be added to
     * @param item the element to add
     * @return a new array with the item inserted and still satisfying
     * the heap properties.
     */
    public Comparable[] insert(Comparable[] heap, Comparable item)
    {
        Comparable[] newHeap = new Comparable[heapSize + 2];
        for (int i = 1; i < heapSize + 1; i++)
        {
            newHeap[i] = heap[i];
        }
        newHeap[heapSize+1] = item;
        heapSize++;

        buildHeap(newHeap);

        return newHeap;
    }

    /**
     * The heapSort method uses heaps to sort an unordered list.  First it takes in
     * an array in arbitrary order.  Then it sets the heapSize to 1 less than the length
     * of the array.  It builds the array into a heap.  Then, it repeatedly copies the
     * root of the heap into a new array, then removes the root.  This way, we are always
     * taking the next-smallest value and putting it into the array.  The time complexity
     * for the heapSort method is O(n log n)s
     * @param heap the array to be sorted
     * @return the original array but with all elements in order.
     */
    public Comparable[] heapSort(Comparable[] heap)
    {
        int len = heap.length;
        heapSize = len - 1;
        buildHeap(heap);
        Comparable[] sorted = new Comparable[len];
        for (int i = 1; i < len; i++)
        {
            sorted[i] = remove(heap);
        }
        return sorted;
    }
}