import Queue_Lucas_p3.*;
/**
 * The QueueTester class does a simple test of the
 * ArrayQueue class, adding integers and getting
 * rid of them, until finally seeing if it is
 * empty.
 * @author Lucas Yuan
 * @version October 25th, 2024
 */
public class QueueTester {
    public static void main(String[] args) 
    {
        ArrayQueue<Integer> queue = new ArrayQueue<Integer>();
        queue.enqueue(5);
        queue.enqueue(12);
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.isEmpty());
        queue.enqueue(12);
        queue.enqueue(12);
        queue.enqueue(124);
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        queue.enqueue(98);
        queue.enqueue(145);
        queue.enqueue(1434);
        System.out.println(queue.isEmpty());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.isEmpty());
        System.out.println(queue.dequeue()); // supposed to throw exception
    }
}
