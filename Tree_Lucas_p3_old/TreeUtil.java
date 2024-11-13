import Tree_Lucas_p3.TreeNode;

/**
 * The TreeUtil class provides several utility
 * methods for operating on a binary tree.  You can
 * find the leftmost and rightmost nodes, along
 * with other methods.
 * @author Lucas Yuan
 * @version November 1st, 2024
 */
public class TreeUtil {

    /**
     * @param t root node
     * @return value contained in leftmost node
     */
    public static Object leftmost(TreeNode t)
    {
        if (t == null)
        {
            return null;
        }
        else
        {
            while (t.getLeft() != null)
            {
                t = t.getLeft();
            }
            return t.getValue();
        }
    }

    /**
     * @param t root node
     * @return value contained in rightmost node.
     */
    public static Object rightmost(TreeNode t)
    {
        if (t == null)
        {
            return null;
        }
        else
        {
            while (t.getRight() != null)
            {
                t = t.getRight();
            }
            return t.getValue();
        }
    }

    /**
     * @param t root of the tree
     * @return the maximum depth of the tree, and
     *         -1 if the tree is empty
     */
    public static int maxDepth(TreeNode t)
    {
        if (t == null)
        {
            return -1;
        }
        else if (t.getLet() == null && t.getRight() == null)
        {
            return 1;
        }
        else
        {
            int maxLeft = t.getLeft().maxDepth();
            int maxRight = t.getRight().maxDepth();
            if (maxLeft > maxRight)
            {
                return maxLeft+1;
            }
            else
            {
                return maxRight+1;
            }
        }
    }
}
