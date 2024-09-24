import java.util.Iterator;
import java.util.ListIterator;

/**
 * The MyLinkedList class provides an implementation of
 * the LinkedList data structure in Java.  It also has a 
 * nested class which implements the Iterator interface,
 * which acts as an Iterator.
 * 
 * @author Lucas Yuan
 *		   with assistance from: Ms. Mittal, who wrote the 
 * 		   skeleton code
 * @version September 23, 2024
 */
public class MyLinkedList<E>
{
	private DoubleNode first;
	private DoubleNode last;
	private int size;
	private boolean modified = false; // for Iterator.next method so that it throws an exception if the list
							  // has been modified since the Iterator was constructed.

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

	/**
	 * @return size of the MyLinkedList
	 */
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
	 * @param index the index to change the value at
	 * @param obj the new value to change to
	 * @return the old value at position index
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
	 * @param obj object value to add to MyLinkedList
	 * @return true
	* @postcondition appends obj to end of list; returns true
	*/
	public boolean add(E obj)
	{
		modified = true;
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
	 * @param index the index of the node to be removed
	 * @return the value of the node removed
	* @postcondition removes element from position index, moving elements
	*               at position index + 1 and higher to the left
	*               (subtracts 1 from their indices) and adjusts size
	               returns the element formerly at the specified position
	*/
	public E remove(int index)
	{
		modified = true;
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
	 * @param index the index to add the new node at
	 * @param obj the value of the new node
	* @precondition  0 <= index <= size
	* @postcondition inserts obj at position index,
	*                moving elements at position index and higher
	*                to the right (adds 1 to their indices) and adjusts size
	*/
	public void add(int index, E obj)
	{
		modified = true;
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

	/**
	 * @param obj the value of the node to add
	 * @postcondition new node is added to the start
	 * of the list
	 */
	public void addFirst(E obj)
	{
		modified = true;
		size++;
		DoubleNode newFirst = new DoubleNode(obj);
		first.setPrevious(newFirst);
		newFirst.setNext(first);
		first = newFirst;
	}

	/**
	 * @param obj the value of the node to add
	 * @postcondition new node is added to the end
	 * of the list
	 */
	public void addLast(E obj)
	{
		modified = true;
		add(obj);
		size++;
	}

	/**
	 * @return the value of the first node
	 */
	public E getFirst()
	{
		return (E) first.getValue();
		//(You will need to promise the return value is of type E.)
	}

	/**
	 * @return the value of the last node
	 */
	public E getLast()
	{
		return (E) last.getValue();
		//(You will need to promise the return value is of type E.)
	}

	/**
	 * @return the value of the first node
	 * @postcondition the first node is removed
	 */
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

	/**
	 * @return the value of the last node
	 * @postcondition the last node is removed
	 */
	public E removeLast()
	{
		if (size > 1)
		{
			size--;
			last.getPrevious().setNext(null);
			last.setPrevious(null);
			E returnValue = (E) last.getValue();
			last = last.getPrevious();
			return returnValue;
		}

		else
		{
			size--;
			E returnValue = (E) last.getValue();
			last = null;
			return returnValue;
		}
		//(You will need to promise the return value is of type E.)
	}

	/**
	 * @return a MyLinkedListIterator nested class
	 */
	public Iterator<E> iterator()
	{
		return new MyLinkedListIterator();
	}

	private class MyLinkedListIterator implements Iterator<E>
	{
		private DoubleNode nextNode;

		/**
		 * @postcondition initializes the cursor to be right before
		 * the first node of the MyLinkedList
		 */
		public MyLinkedListIterator()
		{
			nextNode = first;
			modified = false;
		}

		/**
		 * @return whether there is a node to the right of the
		 * cursor or not
		 */
		public boolean hasNext()
		{
			return (nextNode != null);
		}

		/**
		 * @return the value of the node originally to the right 
		 * of the cursor
		 * @postcondition the cursor has moved right by one node
		 */
		public E next()
		{
			if (!hasNext())
			{
				throw new RuntimeException("reached end of list");
			}

			if (modified)
			{
				throw new RuntimeException("list has been modified since construction of Iterator");
			}

			E returnValue = (E) nextNode.getValue();
			nextNode = nextNode.getNext();
			return returnValue;
			
			//(You will need to promise the return value is of type E.)
		}

		/**
		 * @postcondition the node immediately to the left of
		 * the cursor is removed
		 */
		public void remove()
		{
			if (hasNext())
			{
				if (nextNode == first)
				{
					throw new RuntimeException("at the beginning of linked list");
				}

				if (nextNode.getPrevious() == first)
				{
					// nextNode.setPrevious(null);
					// first.setNext(null);
					// first = nextNode;
					// size--;
					removeFirst();
				}

				else
				{
					DoubleNode previous = nextNode.getPrevious();
					DoubleNode beforePrevious = previous.getPrevious();
					beforePrevious.setNext(nextNode);
					nextNode.setPrevious(beforePrevious);
					previous.setNext(null);
					previous.setPrevious(null);
					size--;
				}
			}

			else
			{
				removeLast();
			}
		}
	}
}