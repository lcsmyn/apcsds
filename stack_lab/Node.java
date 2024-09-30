package stack_lab;

public class Node<E> 
{
    private E value;
    private Node<E> next;

    public Node(E myValue, Node<E> myNext)
    {
        value = myValue;
        next = myNext;
    }

    public E getValue()
    {
        return value;
    }

    public Node<E> getNext()
    {
        return next;
    }

    public void setValue(E newValue)
    {
        value = newValue;
    }

    public void setNext(Node<E> newNext)
    {
        next = newNext;
    }
}
