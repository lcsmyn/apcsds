import javax.management.RuntimeErrorException;

/**
* Write a complete class description of  MyLocation  here.
*/
public class MyLocation implements Comparable
{
    private int row;
    private int col;

    /**
     * Constructor: MyLocation()
     * Usage: MyLocation loc = new MyLocation(row, col);
     * -----------------------------
     * creates a MyLocation object with the given row & col
     * 
     * @param r - row of this MyLocation
     * @param c - column of this MyLocaiton
     */
    public MyLocation(int r, int c)
    {
        row = r;
        col = c;
    }

    /**
     * Method: getRow()
     * Usage: 
     */
    public int getRow()
    {
        return -1;
    }

    /**
     * Method: getCol()
     * Usage: 
     */
    public int getCol()
    {
        return -1;
    }

    /**
     * Method: equals()
     * Usage: 
     */
    public boolean equals(Object other)
    {
        return false;
    }

    /**
     * Method: toString()
     * Usage: 
       */
    public String toString()
    {
        return "";
    }

    /**
     * Method: compareTo()
     * Usage: 
     */
    public int compareTo(Object x)
    {
        if (x instanceof MyLocation)
        {
            MyLocation loc = (MyLocation) x;
            if (row != loc.row)
            {
                return row - loc.row;
            }
            else
            {
                return col - loc.col;
            }
        }
        else
        {
            throw new RuntimeException("skibidi!!");
        }
    }
}