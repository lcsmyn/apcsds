import java.util.*;
/**
 * The MyTreeSet provides an implementation of a set using binary trees.
 * You can access the size of the TreeSet, check if it contains an object,
 * add and remove objects, and create an iterator for the MyTreeSet.
 */
public class MyTreeSet<E>
{
	private TreeNode root;
	private int size;
	private TreeDisplay display;

	/**
	 * Constructor
	 */
	public MyTreeSet()
	{
		// Initialize all instance variables 
		display = new TreeDisplay();
		size = 0;
	}

	/**
	 * @return size of TreeSet
	 */
	public int size()
	{
		return size;
	}

	/**
	 * @param obj the object to check if the MyTreeSet contains
	 * @return whether the MyTreeSet contains the object
	 */
	public boolean contains(Object obj)
	{
		return BSTUtilities.contains(root, (Comparable) obj, display);
	}

	/**
	 * Adds object to the MyTreeSet if it's not already present
	 * @param obj the object to add
	 * @return true if object not already in MyTreeSet, false otherwise
	 */
	public boolean add(E obj)
	{
		if (contains(obj))
		{
			return false;
		}
		else
		{
			root = BSTUtilities.insert(root, (Comparable) obj, display);
			size++;
			return true;
		}
	}

	/**
	 * Removes an object if it is present in the MyTreeSet
	 * @param obj the object to remove
	 * @return true if it's present, false if it doesn't
	 */
	public boolean remove(Object obj)
	{
		if (contains(obj))
		{
			root = BSTUtilities.delete(root, (Comparable) obj, display);
			size--;
			return true;
		}
		else
		{
			return false;
		}
	}

	/**
	 * Creates ArrayList with the inorder of the tree
	 * @param t root node of the tree
	 * @param list list to put the inorder in 
	 */
	private void inOrder(TreeNode t, ArrayList<E> list)
	{
		if (t != null)
		{
			inOrder(t.getLeft(), list);
			list.add((E) t.getValue());
			inOrder(t.getRight(), list);
		}
	}

	/**
	 * @return iterator for the MyTreeSet
	 */
	public Iterator<E> iterator()
	{
		return new MyTreeSetIterator();
	}

	/**
	 * @return the string form of the root
	 */
	public String toString()
	{
		return toString(root);
	}

	/**
	 * @param t a TreeNode
	 * @return the left TreeNode followed by the value followed by the right TreeNode
	 */
	private String toString(TreeNode t)
	{
		if (t == null)
			return " ";
		return toString(t.getLeft()) + t.getValue() + toString(t.getRight());
	}

	private class MyTreeSetIterator implements Iterator<E>
	{
		private int nextIndex;
		private ArrayList<E> ordered;

		/**
		 * Constructor.  Initializes instance variables.
		 */
		public MyTreeSetIterator()
		{
			nextIndex = 0;
			ordered = new ArrayList<E>();
			inOrder(root, ordered);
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
				throw new RuntimeException("at the end of the list");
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
	
			MyTreeSet.this.remove(ordered.get(nextIndex-1));
			ordered.remove(nextIndex-1);
			nextIndex--;
		}
	}
}