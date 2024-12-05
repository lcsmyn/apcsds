/**
* The TreeNode class creates a node that contains an
* object value, a reference to the left node,
* and a reference to the right node.  It is used to 
* create a tree
*
* @author Lucas Yuan
*		  with assistance from: Ms. Mittal, who wrote
		  the skeleton code
* @version September 23, 2024
*/
public class TreeNode
{
	private Object value;
	private TreeNode left;
	private TreeNode right;

	/**
	 * @param v object value to be stored within TreeNode
	 * @postcondition initializes TreeNode class with relevant
	 * parameters
	 */
	public TreeNode(Object v)
	{
		value = v;
		left = null;
		right = null;
	}

    /**
	 * @param v object value to be stored within TreeNode
     * @param left the left node
     * @param right the right node
	 * @postcondition initializes TreeNode class with relevant
	 * parameters
	 */
    public TreeNode(Object v, TreeNode myLeft, TreeNode myRight)
    {
        value = v;
		left = myLeft;
		right = myRight;
    }

	/**
	 * @return the value contained within this TreeNode
	 */
	public Object getValue()
	{
		return value;
	}

	/**
	 * @return node to the left of this
	 */
	public TreeNode getLeft()
	{
		return left;
	}

	/**
	 * @return node to the right of this
	 */
	public TreeNode getRight()
	{
		return right;
	}

	/**
	 * @param v what to set the value to
	 */
	public void setValue(Object v)
	{
		value = v;
	}

	/**
	 * @param p what to set the left TreeNode to
	 */
	public void setLeft(TreeNode p)
	{
		left = p;
	}

	/**
	 * @param n what to set the left TreeNode to
	 */
	public void setRight(TreeNode n)
	{
		right = n;
	}
}