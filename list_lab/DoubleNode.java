/**
* The DoubleNode class creates a node that contains an
* object value, a reference to the previous node,
* and a reference to the next node.  It is used to 
* create a doubly linked list.
*
* @author Lucas Yuan
*		  with assistance from: Ms. Mittal, who wrote
		  the skeleton code
* @version September 23, 2024
*/
public class DoubleNode
{
	private Object value;
	private DoubleNode previous;
	private DoubleNode next;

	/**
	 * @param v object value to be stored within DoubleNode
	 * @postcondition initializes DoubleNode class with relevant
	 * parameters
	 */
	public DoubleNode(Object v)
	{
		value = v;
		previous = null;
		next = null;
	}

	/**
	 * @return the value contained within this DoubleNode
	 */
	public Object getValue()
	{
		return value;
	}

	/**
	 * @return node before this
	 */
	public DoubleNode getPrevious()
	{
		return previous;
	}

	/**
	 * @return node after this
	 */
	public DoubleNode getNext()
	{
		return next;
	}

	/**
	 * @param v what to set the value to
	 */
	public void setValue(Object v)
	{
		value = v;
	}

	/**
	 * @param p what to set the previous DoubleNode to
	 */
	public void setPrevious(DoubleNode p)
	{
		previous = p;
	}

	/**
	 * @param n what to set the previous DoubleNode to
	 */
	public void setNext(DoubleNode n)
	{
		next = n;
	}
}