package Queue_Lucas_p3;

/**
 * The MyQueue interface provides functionality
 * to implement a queue data structure with generic
 * types.
 * @author Lucas Yuan
 * @version October 21st, 2024
 */
public interface MyQueue<E> 
{
    /**
     * @param element element to add to the queue
     *                at the rear
     */
    public void enqueue(E element);

    /**
     * Removes the front element of the queue, throws
     * exception if queue is empty
     * @return the former front element of the queue
     *         which has now been removed
     */
    public E dequeue();

    /**
     * Returns front element of the queue without
     * removing it.  Throws exception if queue
     * is empty
     * @return front element of the queue
     */
    public E peek();

    /**
     * @return if the queue is empty
     */
    public boolean isEmpty();

    /** 
     * @return the number of elements in the queue
     */
    public int size();
}
