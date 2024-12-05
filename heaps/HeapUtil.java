public class HeapUtil {
    private int heapSize;

    public HeapUtil()
    {
        heapSize = 0;
    }

    public HeapUtil(int myHeapSize)
    {
        heapSize = myHeapSize;
    }

    public void heapify(Comparable[] heap, int index)
    {
        int leftIndex = 2*index;
        int rightIndex = 2*index + 1;
        Comparable parent = heap[index];
        if (leftIndex < heap.length && rightIndex < heap.length)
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
        else if (leftIndex == heap.length - 1)
        {
            Comparable left = heap[leftIndex];
            if (parent.compareTo(left) > 0)
            {
                heap[leftIndex] = parent;
                heap[index] = left;
            }
        }
    }

    public void buildHeap(Comparable[] heap)
    {
        for (int i = heap.length/2; i > 0; i--)
        {
            heapify(heap, i);
        }
    }
}