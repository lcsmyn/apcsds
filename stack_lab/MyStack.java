package stack_lab;

import java.util.EmptyStackException;

public class MyStack<E> 
{
    private Node<E> top;

    public MyStack()
    {
        top = null;
    }

    public E push(E item)
    {
        top = new Node(item, top);
        return item;
    }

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

    public E pop()
    {
        if (isEmpty())
        {
            throw new EmptyStackException();
        }
        else
        {
            Node<E> newTop = top.getNext();
            E returnValue = top.getValue();
            top = null;
            top = newTop;
            return returnValue;
        }
    }

    public boolean isEmpty()
    {
        return (top == null);
    }

    public int search(E object)
    {
        MyStack<E> otherStack = new MyStack<E>();
        int index = 1;

        while ((top.getValue() != object) && !isEmpty())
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

    public int size()
    {
        if (isEmpty())
        {
            return 0;
        }

        MyStack<E> otherStack = new MyStack<E>();
        int size = 1;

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

        // Node<E> currentNode = top;
        // int currentSize = 1;
        // while (currentNode != null)
        // {
        //     currentNode = currentNode.getNext();
        //     currentSize++;
        // }

        // return currentSize;
    }
}
