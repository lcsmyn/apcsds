import java.util.Iterator;
import java.util.ListIterator;

public class MyArrayList<E>
{
	private int size;
	private Object[] values;  //(Java doesn't let us make an array of type E)

	public MyArrayList()
	{
		size = 0;
		values = new Object[1];
	}

	public String toString()
	{
		if (size == 0)
			return "[]";

		String s = "[";
		for (int i = 0; i < size - 1; i++)
			s += values[i] + ", ";
		return s + values[size - 1] + "]";
	}

	/**
	* @postcondition replaces the array with one that is
	*               twice as long, and copies all of the
	*               old elements into it
	*				called when the array is full
	*/
	private void doubleCapacity()
	{
		Object[] doubled = new Object[2*size];

		for (int i = 0; i < size; i++)
		{
			doubled[i] = values[i];
		}

		values = doubled;
	}

	/**
	* @return returns the length of the array
	*/
	public int getCapacity()
	{
		return values.length;
	}

	/**
	 * 
	 * @return size of the MyArrayList (number of elements currently occupied)
	 */
	public int size()
	{
		return size;
	}

	/**
	 * 
	 * @param index to get value from
	 * @return the value at that index
	 */
	public E get(int index)
	{
		return (E) values[index];

		//(You will need to promise the return value is of type E.)
	}

	/** 
	 * @param index to set value
	 * @param obj to replace object at index with
	 * @return the old value 
	* @postcondition replaces the element at position index with obj
	*               returns the element formerly at the specified position
	*/
	public E set(int index, E obj)
	{
		E oldValue = (E) values[index];
		values[index] = obj;
		return oldValue;

		//(You will need to promise the return value is of type E.)
	}

	/**
	 * @param obj the object to add to the MyArrayList
	 * @return true
	* @postcondition appends obj to end of list; returns true
	*/
	public boolean add(E obj)
	{
		if (values.length == size)
		{
			doubleCapacity();
			values[size] = obj;
			size++;
			return true;
		}

		else
		{
			values[size] = obj;
			size++;
			return true;
		}
		/* if values is already full, call doubleCapacity before adding */
	}

	/**
	 * @param index the index to remove from
	 * @return the object originally at index in values
	* @postcondition removes element from position index, moving elements
	*               at position index + 1 and higher to the left
	*               (subtracts 1 from their indices) and adjusts size
	*               returns the element formerly at the specified position
	*/
	public E remove(int index)
	{
		E returnValue = (E) values[index];

		for (int i = index+1; i < size; i++)
		{
			values[i-1] = values[i];
		}

		values[size-1] = null;
		size--;

		return returnValue;
		//(You will need to promise the return value is of type E.)
	}

	public Iterator<E> iterator()
	{
		return new MyArrayListIterator();
	}

	/**
	* @precondition  0 <= index <= size
	* @postcondition inserts obj at position index,
	*               moving elements at position index and higher
	*               to the right (adds 1 to their indices) and adjusts size
	*/
	public void add(int index, E obj)
	{
		int capacity = getCapacity();
		if (size == capacity)
		{
			doubleCapacity();
		}

		for (int i = size-1; i >= index; i--)
		{
			values[i+1] = values[i];
		}

		values[index] = obj;
		size++;
	}

	private class MyArrayListIterator implements Iterator<E>
	{
		//the index of the value that will be returned by next()
		private int nextIndex;

		public MyArrayListIterator()
		{
			nextIndex = 0;
		}

		public boolean hasNext()
		{
			if (nextIndex == size)
			{
				return false;
			}

			return true;
		}

		public E next()
		{
			E returnValue = (E) values[nextIndex];
			if (!hasNext())
			{
				throw new RuntimeException("no index next");
			}

			nextIndex++;
			return returnValue;
			//(You will need to promise the return value is of type E.)
		}

		//@postcondition removes the last element that was returned by next
		public void remove()
		{
			MyArrayList.this.remove(nextIndex-1);
			nextIndex--;

		}
	}
}
