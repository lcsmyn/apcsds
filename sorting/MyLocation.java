import javax.management.RuntimeErrorException;

/**
* The MyLocation class is a comparable object which represents a position in
* an array.  It has instance variables for row and column position and a 
* method to compare two MyLocation objects.
* @author Lucas Yuan
* @version February 21, 2025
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
        System.out.println(this);
    }

    /**
     * Method: getRow()
     * Usage: gets the row of the object
     * @return the row of the MyLocation object
     */
    public int getRow()
    {
        return -1;
    }

    /**
     * Method: getCol()
     * Usage: gets the column of the object
     * @return the column of the MyLocation object
     */
    public int getCol()
    {
        return -1;
    }

    /**
     * Method: equals()
     * Usage: checks if this object is equal to another
     * @param other object to check if it's equal to
     * @return whether the other object is a MyLocation and has
     * the same row and column values
     */
    public boolean equals(Object other)
    {
        if (other instanceof MyLocation)
        {
            MyLocation loc = (MyLocation) other;
            return (col == loc.col && row == loc.row);
        }
        else
        {
            return false;
        }
    }

    /**
     * Gives the hash code for this MyLocation object
     * @return sum of row and col, the hash code
     */
    public int hashCode()
    {
        return row+col;
    }

    /**
     * Method: toString()
     * Usage: converts the object to a string form
     * @return the row and column of the MyLocation in an ordered pair
     */
    public String toString()
    {
        return "(" + row + ", " + col + ")";
    }

    /**
     * Method: compareTo()
     * Usage: compares an object to this current object
     * @param x an object
     * @return a negative number if x has a lower row, or if it has equal row but lower
     * column.  If they have equal rows and columns it returns 0.  Otherwise it returns
     * a positive number.  If x is not a MyLocation it throws an exception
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
            throw new RuntimeException("not comparable");
        }
    }
}