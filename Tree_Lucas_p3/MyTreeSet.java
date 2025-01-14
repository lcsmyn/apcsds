import java.util.*;
public class MyTreeSet<E>
{
	private TreeNode root;
	private int size;
	private TreeDisplay display;

	public MyTreeSet()
	{
		// Initialize all instance variables 
		display = new TreeDisplay();
		size = 0;
	}

	public int size()
	{
		return size;
	}

	public boolean contains(Object obj)
	{
		return BSTUtilities.contains(root, (Comparable) obj, display);
	}

	// if obj is not present in this set, adds obj and
	// returns true; otherwise returns false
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

	// if obj is present in this set, removes obj and
	// returns true; otherwise returns false}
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

	private void inOrder(TreeNode t, ArrayList<E> list)
	{
		if (t != null)
		{
			inOrder(t.getLeft(), list);
			list.add((E) t.getValue());
			inOrder(t.getRight(), list);
		}
	}

	public Iterator<E> iterator()
	{
		return new MyTreeSetIterator();
	}

	public String toString()
	{
		return toString(root);
	}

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

		public MyTreeSetIterator()
		{
			nextIndex = 0;
			ordered = new ArrayList<E>();
			inOrder(root, ordered);
		}

		public boolean hasNext()
		{
			if (nextIndex == ordered.size())
			{
				return false;
			}

			return true;
		}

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