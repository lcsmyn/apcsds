/**
 * A collection of static methods for operating on binary search trees.
 * Checks if the BST contains a certain value, there is a method to insert
 * a node with value into the BST, and a method to delete a node
 * from the BST.
 * @author Lucas Yuan
 * @version November 20th, 2024
 * 
 */
public abstract class BSTUtilities
{
	/**
	 * @precondition:  t is a binary search tree in ascending order
	 * @postcondition: returns true if t contains the value x;
	 *               otherwise, returns false
	*/
	public static boolean contains(TreeNode t, Comparable x, TreeDisplay display)
	{
		if (t == null)
		{
			return false;
		}
		display.visit(t);
		int compared = x.compareTo(t.getValue());
		if (compared > 0)
		{
			return contains(t.getRight(), x, display);
		}
		if (compared < 0)
		{
			return contains(t.getLeft(), x, display);
		}
		if (compared == 0)
		{
			return true;
		}
		return false;
	}

	/**
	 * @precondition:  t is a binary search tree in ascending order
	 * @postcondition: if t is empty, returns a new tree containing x;
	 *               otherwise, returns t, with x having been inserted
	 *               at the appropriate position to maintain the binary
	 *               search tree property; x is ignored if it is a
	 *               duplicate of an element already in t; only one new
	 *               TreeNode is created in the course of the traversal
	*/
	public static TreeNode insert(TreeNode t, Comparable x, TreeDisplay display)
	{
		if (t == null)
		{
			return new TreeNode(x);
		}
		boolean condition = true;
		TreeNode temp = t;
		while (condition)
		{
			display.visit(temp);
			int compared = x.compareTo(temp.getValue());
			if (compared > 0)
			{
				if (temp.getRight() == null)
				{
					temp.setRight(new TreeNode(x));
					condition = false;
				}
				else
				{
					temp = temp.getRight();
				}
			}
			if (compared < 0)
			{
				if (temp.getLeft() == null)
				{
					temp.setLeft(new TreeNode(x));
					condition = false;
				}
				else
				{
					temp = temp.getLeft();
				}
			}
			if (compared == 0)
			{
				condition = false;
			}
		}
		return t;
	}

	/**
	 * @precondition:  t is a binary search tree in ascending order
	 * @postcondition: returns a pointer to a binary search tree,
	 *               in which the value at node t has been deleted
	 *               (and no new TreeNodes have been created)
	*/
	private static TreeNode deleteNode(TreeNode t, TreeDisplay display)
	{
		TreeNode left = t.getLeft();
		TreeNode right = t.getRight();
		if (left == null && right == null)
		{
			return null;
		}
		else if (left != null && right == null)
		{
			return left;
		}
		else
		{
			if (right.getLeft() == null)
			{
				TreeNode deleted = new TreeNode(right.getValue());
				deleted.setLeft(left);
				deleted.setRight(right.getRight());
				return deleted;
			}
			else
			{
				TreeNode temp = right;
				while (temp.getLeft().getLeft() != null)
				{
					temp = temp.getLeft();
				}
				TreeNode successor = temp.getLeft();
				t.setValue(successor.getValue());
				temp.setLeft(successor.getRight());
				return t;
			}
		}
	}

	/**
	 * @precondition:  t is a binary search tree in ascending order
	 * @postcondition: returns a pointer to a binary search tree,
	 *                 in which the value x has been deleted (if present)
	 *                 (and no new TreeNodes have been created)
	*/
	public static TreeNode delete(TreeNode t, Comparable x, TreeDisplay display)
	{
		if (contains(t, x, display))
		{
			TreeNode temp = t;
			if (x.equals(t.getValue()))
			{
				System.out.println("got here");
				t = deleteNode(t, display);
			}
			else
			{
				while (!(temp.getRight() != null && x.equals(temp.getRight().getValue()))
					&& !(temp.getLeft() != null && x.equals(temp.getLeft().getValue())))
				{
					int compared = x.compareTo(temp.getValue());
					if (compared > 0)
					{
						temp = temp.getRight();
					}
					if (compared < 0)
					{
						temp = temp.getLeft();
					}
				}
				TreeNode right = temp.getRight();
				TreeNode left = temp.getLeft();
				if (right != null && x.equals(right.getValue()))
				{
					temp.setRight(deleteNode(right, display));
				}
				if (left != null && x.equals(left.getValue()))
				{
					temp.setLeft(deleteNode(left, display));
				}
			}
		}
		return t;
	}
}