public class RandomTesting {
    public static int floor(TreeNode t, int x)
    {
        if (t == null)
        {
            return -1;
        }
        int value = (int) t.getValue();
        if (value > x)
        {
            return floor(t.getLeft(), x);
        }
        else
        {
            return Math.max(value, floor(t.getRight(), x));
        }
    }
    public static int floorIt(TreeNode t, int x)
    {
        if (t == null)
        {
            return -1;
        }
        TreeNode temp = t;
        while (temp != null && (int) temp.getValue() > x)
        {
            temp = temp.getLeft();
        }
        if (temp == null)
        {
            return -1;
        }
        while (temp.getRight() != null && (int) temp.getRight().getValue() <= x)
        {
            temp = temp.getRight();
        }
        return (int) temp.getValue();
    }
    public static void main(String[] args) {
        TreeDisplay display = new TreeDisplay();
        TreeNode t = new TreeNode(9);
        BSTUtilities.insert(t, 3, display);
        BSTUtilities.insert(t, 10, display);
        BSTUtilities.insert(t, 2, display);
        BSTUtilities.insert(t, 8, display);
        System.out.println(floorIt(t, 12));
        System.out.println(floorIt(t, 9));
        System.out.println(floorIt(t, 1));
    }
}
