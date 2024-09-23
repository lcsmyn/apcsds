import java.util.Iterator;
import java.util.ListIterator;

public class MyLinkedList<E>
{
	private DoubleNode first;
	private DoubleNode last;
	private int size;

	public MyLinkedList()
	{
		first = null;
		last = null;
		size = 0;
	}

	public String toString()
	{
		DoubleNode node = first;
		if (node == null)
			return "[]";
		String s = "[";
		while (node.getNext() != null)
		{
			s += node.getValue() + ", ";
			node = node.getNext();
		}
		return s + node.getValue() + "]";
	}

	/** 
	* @precondition  0 <= index <= size / 2
	* @postcondition starting from first, returns the node
	*               with given index (where index 0
	*               returns first)
	*/
	private DoubleNode getNodeFromFirst(int index)
	{
		DoubleNode node = first;

		if (index == 0)
		{
			return node;
		}

		for (int i = 1; i <= index; i++) 
		{
			node = node.getNext();
		}

		return node;	
	}

	/** 
	* @precondition  size / 2 <= index < size
	* @postcondition starting from last, returns the node
	*               with given index (where index size-1
	*               returns last)
	*/
	private DoubleNode getNodeFromLast(int index)
	{
		DoubleNode node = last;

		if (index == size-1)
		{
			return node;
		}

		for (int i = size-2; i >= index; i--) 
		{
			node = node.getPrevious();
		}

		return node;	
		}

	/** 
	* @precondition  0 <= index < size
	* @postcondition starting from first or last (whichever
	*               is closer), returns the node with given
	*               index
	*/
	private DoubleNode getNode(int index)
	{
		if (index <= size/2)
		{
			return getNodeFromFirst(index);
		}

		else
		{
			return getNodeFromLast(index);
		}
	}

	public int size()
	{
		return size;
	}

	public E get(int index)
	{
		return (E) getNode(index).getValue();
		//(You will need to promise the return value is of type E.)
	}

	/** 
	* @postcondition replaces the element at position index with obj
	               returns the element formerly at the specified position
	*/
	public E set(int index, E obj)
	{
		DoubleNode replaceNode = getNode(index);
		E returnValue = (E) replaceNode.getValue();
		replaceNode.setValue(obj);
		return returnValue;
		//(You will need to promise the return value is of type E.)
	}

	/**
	* @postcondition appends obj to end of list; returns true
	*/
	public boolean add(E obj)
	{
		size++;

		if (first == null)
		{
			first = new DoubleNode(obj);
			last = first;
			return true;
		}

		else
		{
			DoubleNode addNode = new DoubleNode(obj);
			addNode.setPrevious(last);
			addNode.setNext(null);
			last.setNext(addNode);
			last = addNode;
			return true;
		}
	}

	/** 
	* @postcondition removes element from position index, moving elements
	*               at position index + 1 and higher to the left
	*               (subtracts 1 from their indices) and adjusts size
	               returns the element formerly at the specified position
	*/
	public E remove(int index)
	{
		DoubleNode deleteNode = getNode(index);
		E returnValue = (E) deleteNode.getValue();

		if (size > 1)
		{
			if (index == 0)
			{
				DoubleNode newFirst = first.getNext();
				first.setNext(null);
				newFirst.setPrevious(null);
				first = newFirst;
			}

			else if (index == size-1)
			{
				DoubleNode newLast = last.getPrevious();
				last.setPrevious(null);
				newLast.setNext(null);
				last = newLast;
			}

			else
			{
				DoubleNode next = deleteNode.getNext();
				DoubleNode prev = deleteNode.getPrevious();
				deleteNode.setNext(null);
				deleteNode.setPrevious(null);
				next.setPrevious(prev);
				prev.setNext(next);
			}
		}

		else
		{
			first = null;
		}

		size--;
		return returnValue;
		//(You will need to promise the return value is of type E.)
	}

	/** 
	* @precondition  0 <= index <= size
	* @postcondition inserts obj at position index,
	*                moving elements at position index and higher
	*                to the right (adds 1 to their indices) and adjusts size
	*/
	public void add(int index, E obj)
	{
		// size++;
		// add(null);
		// for (int i = size-1; size > index; i--)
		// {
		// 	DoubleNode thisNode = getNode(i);
		// 	DoubleNode prevNode = getNode(i-1);
		// 	thisNode.setValue(prevNode.getValue());
		// }
		
		// last = getNode(size-1);
		// getNode(index).setValue(obj);

		DoubleNode addNode = new DoubleNode(obj);

		if (index == 0)
		{
			addFirst(obj);
		}

		else if (index == size-1)
		{
			addLast(obj);
		}

		else
		{
			DoubleNode next = getNode(index);
			DoubleNode prev = getNode(index-1);
			addNode.setNext(next);
			addNode.setPrevious(prev);
			next.setPrevious(addNode);
			prev.setNext(addNode);
			size++;
		}
	}

	public void addFirst(E obj)
	{
		size++;
		DoubleNode newFirst = new DoubleNode(obj);
		first.setPrevious(newFirst);
		newFirst.setNext(first);
		first = newFirst;
	}

	public void addLast(E obj)
	{
		add(obj);
		size++;
	}

	public E getFirst()
	{
		return (E) first.getValue();
		//(You will need to promise the return value is of type E.)
	}

	public E getLast()
	{
		return (E) last.getValue();
		//(You will need to promise the return value is of type E.)
	}

	public E removeFirst()
	{
		size--;
		DoubleNode newFirst = first.getNext();
		E returnValue = (E) first.getValue();
		first.setNext(null);
		newFirst.setPrevious(null);
		first = newFirst;
		return returnValue;
		//(You will need to promise the return value is of type E.)
	}

	public E removeLast()
	{
		size--;
		last.getPrevious().setNext(null);
		last.setPrevious(null);
		E returnValue = (E) last.getValue();
		last = last.getPrevious();
		return returnValue;
		//(You will need to promise the return value is of type E.)
	}

	public Iterator<E> iterator()
	{
		return new MyLinkedListIterator();
	}

	private class MyLinkedListIterator implements Iterator<E>
	{
		private DoubleNode nextNode;

		public MyLinkedListIterator()
		{
			throw new RuntimeException("INSERT MISSING CODE HERE");
		}

		public boolean hasNext()
		{
			throw new RuntimeException("INSERT MISSING CODE HERE");
		}

		public E next()
		{
			throw new RuntimeException("INSERT MISSING CODE HERE");

			//(You will need to promise the return value is of type E.)
		}

		//@postcondition removes the last element that was returned by next
		public void remove()
		{
			throw new RuntimeException("INSERT MISSING CODE HERE");
		}
	}
}