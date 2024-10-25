package Queue_Lucas_p3;
/**
 * The ArrayQueue class creates a queue data structure
 * by implementing the interface MyQueue.  It uses
 * an array to store the values of the queue
 * and creates a new array every time the
 * queue is updated
 * @author Lucas Yuan
 * @version October 21st, 2024
 */
public class ArrayQueue<E> implements MyQueue<E>
{
    private int size = 0;
    private Object[] queue = new Object[0];

    /**
     * @param element element to add to the queue
     *                at the rear
     */
    public void enqueue(E element)
    {
        Object[] newQueue = new Object[size+1];
        for (int i = 0; i < size; i++)
        {
            newQueue[i] = queue[i];
        }
        newQueue[size] = element;
        queue = newQueue;
        size++;
    }

    /**
     * Removes the front element of the queue, throws
     * exception if queue is empty
     * @return the former front element of the queue
     *         which has now been removed
     */
    public E dequeue()
    {
        if (isEmpty())
        {
            throw new RuntimeException("Empty Queue");
        }
        else
        {
            E returnValue = (E) queue[0];
            Object[] newQueue = new Object[size-1];
            for (int i = 1; i < size; i++)
            {
                newQueue[i-1] = queue[i];
            }
            queue = newQueue;
            size--;
            return returnValue;
        }
    }

    /**
     * Returns front element of the queue without
     * removing it.  Throws exception if queue
     * is empty
     * @return front element of the queue
     */
    public E peek()
    {
        if (isEmpty())
        {
            throw new RuntimeException("Empty Queue");
        }
        else
        {
            return (E) queue[0];
        }
    }

    /**
     * @return if the queue is empty
     */
    public boolean isEmpty()
    {
        return (size == 0);
    }

    /** 
     * @return the number of elements in the queue
     */
    public int size()
    {
        return size;
    }
}
