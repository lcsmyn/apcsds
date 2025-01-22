import java.util.*;
/**
* comment this class completely, and in accordance with the style guide.
*/

public class MyHashSet<E>
{
	private static final int NUM_BUCKETS = 5;
	private LinkedList<E>[] buckets;
	private int size;

	public MyHashSet()
	{
		buckets = new LinkedList[NUM_BUCKETS];
		size = 0;

		//MISSING CODE
	}

	//returns the index of the bucket where obj might be found
	private int toBucketIndex(Object obj)
	{
		return Math.abs(obj.hashCode()) % NUM_BUCKETS;
	}

	public int size()
	{
		return size;
	}

	public boolean contains(Object obj)
	{
		int index = toBucketIndex(obj);
		if (buckets[index] == null)
		{
			return false;
		}
		boolean found = false;
		for (int i = 0; i < buckets[index].size(); i++)
		{
			if (buckets[index].get(i) == obj)
			{
				found = true;
			}
		}
		return found;
	}

	// if obj is not present in this set, adds obj and
	// returns true; otherwise returns false
	public boolean add(E obj)
	{
		if (!contains(obj))
		{
			int index = toBucketIndex(obj);
			if (buckets[index] == null)
			{
				buckets[index] = new LinkedList<E>();
			}
			buckets[index].add(obj);
			size++;
			return true;
		}
		else
		{
			return false;
		}
	}

	// if obj is present in this set, removes obj and
	// returns true; otherwise returns false
	public boolean remove(Object obj)
	{
		if (contains(obj))
		{
			LinkedList<E> bucket = buckets[toBucketIndex(obj)];
			bucket.remove(obj);
			size--;
			return true;
		}
		else
		{
			return false;
		}
	}

	public Iterator iterator()
	{
		return new MyHashSetIterator();
	}

	public String toString()
	{
		String s = "";
		for (int i = 0; i < buckets.length; i++)
		{
			if (buckets[i] != null && buckets[i].size() > 0)
			{
				s += i + ":" + buckets[i] + " ";
			}
		}
		return s;
	}

	private class MyHashSetIterator implements Iterator<E>
	{
		private int nextIndex;
		private ArrayList<E> ordered;

		/**
		 * Constructor.  Initializes instance variables.
		 */
		public MyHashSetIterator()
		{
			nextIndex = 0;
			ordered = new ArrayList<E>();
			for (int i = 0; i < NUM_BUCKETS; i++)
			{
				LinkedList<E> bucket = buckets[i];
				if (bucket != null)
				{
					for (int j = 0; j < bucket.size(); j++)
					{
						ordered.add(bucket.get(j));
					}
				}
			}
		}

		/**
		 * @return if the iterator has a next element
		 */
		public boolean hasNext()
		{
			if (nextIndex == ordered.size())
			{
				return false;
			}

			return true;
		}

		/**
		 * Moves the iterator to the next element
		 * @return the value previously right ahead of the cursor
		 */
		public E next()
		{
			E returnValue = (E) ordered.get(nextIndex);

			if (!hasNext())
			{
				throw new RuntimeException("at the end of the iterator");
			}

			nextIndex++;
			return returnValue;
			//(You will need to promise the return value is of type E.)
		}

		/**
		 * Removes the element currently right behind the cursor.
		 */
		public void remove()
		{
			if (nextIndex == 0)
			{
				throw new RuntimeException("at the start of the list");
			}
	
			MyHashSet.this.remove(ordered.get(nextIndex-1));
			ordered.remove(nextIndex-1);
			nextIndex--;
		}
	}
}