import Queue_Lucas_p3.*;

public class QueueTester {
    public static void main(String[] args) 
    {
        ArrayQueue<Integer> queue = new ArrayQueue<Integer>();
        queue.enqueue(5);
        queue.enqueue(12);
        queue.enqueue(12);
        queue.enqueue(12);
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.isEmpty());
    }
}
