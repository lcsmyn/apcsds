import java.util.EmptyStackException;

/**
 * The MyStack class implements the stack
 * data structure using a singly linked list.
 * It includes methods to pop, push, and peek,
 * and it also has search and size methods
 * 
 * @author Lucas Yuan
 * @version October 2nd, 2024
 */
public class MyStack<E> 
{
    private Node<E> top;

    /**
     * Constructs MyStack object
     */
    public MyStack()
    {
        top = null;
    }

    /**
     * Pushes an item to the top of the stack
     * @param item value contained in new node object
     * @return item
     */
    public E push(E item)
    {
        top = new Node(item, top);
        return item;
    }

    /**
     * Peeks at the highest element in the stack
     * @return the value contained in the highest node
     */
    public E peek()
    {
        if (isEmpty())
        {
            throw new EmptyStackException();
        }
        else
        {
            return top.getValue();
        }
    }

    /**
     * removes the highest element in the stack
     * @return the value of the highest element
     */
    public E pop()
    {
        if (isEmpty())
        {
            throw new EmptyStackException();
        }
        else
        {
            E returnValue = top.getValue();
            top = top.getNext();
            return returnValue;
        }
    }

    /**
     * checks if there are no elements in the stack
     * @return true if stack is empty, false otherwise
     */
    public boolean isEmpty()
    {
        return (top == null);
    }

    /**
     * searches for where the object is located
     * in the stack
     * @param object the value to search for
     * @return the 1-indexed index from the top
     *         of where object is located, -1
     *         if it's not in the stack
     */
    public int search(E object)
    {
        MyStack<E> otherStack = new MyStack<E>();
        int index = 1;

        while (!isEmpty() && (top.getValue() != object))
        {
            otherStack.push(pop());
            index++;
        }

        if (isEmpty())
        {
            index = -1;
        }
        
        while (!otherStack.isEmpty())
        {
            push(otherStack.pop());
        }

        return index;
    }

    /**
     * finds the size of the stack
     * @return size of the stack
     */
    public int size()
    {
        if (isEmpty())
        {
            return 0;
        }

        MyStack<E> otherStack = new MyStack<E>();
        int size = 0;

        while (!isEmpty())
        {
            otherStack.push(pop());
            size++;
        }

        while (!otherStack.isEmpty())
        {
            push(otherStack.pop());
        }

        return size;
    }
}
