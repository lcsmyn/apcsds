/**
 * The Node class implements a simple singly
 * linked node to create a stack
 * 
 * @author Lucas Yuan
 * @version October 2nd, 2024
 */
public class Node<E> 
{
    private E value;
    private Node<E> next;

    /**
     * Constructor for Node class
     * @param myValue value to put in node
     * @param myNext reference of node
     */
    public Node(E myValue, Node<E> myNext)
    {
        value = myValue;
        next = myNext;
    }

    /**
     * gets value contained in Node
     * @return object contained in Node
     */
    public E getValue()
    {
        return value;
    }

    /**
     * gets reference of node
     * @return the next node in the linked list
     */
    public Node<E> getNext()
    {
        return next;
    }

    /**
     * sets value of node
     * @param newValue what to set value to
     */
    public void setValue(E newValue)
    {
        value = newValue;
    }

    /**
     * sets reference of node
     * @param newNext new reference of node
     */
    public void setNext(Node<E> newNext)
    {
        next = newNext;
    }
}
