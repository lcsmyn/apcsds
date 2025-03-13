import java.util.*;
public class MyBoundedGrid<E> {

    private E[][] grid;

    public MyBoundedGrid(int rows, int cols)
    {
        grid = (E[][]) (new Object[rows][cols]);
    }

    public int getNumRows()
    {
        return grid.length;
    }

    public int getNumCols()
    {
        return grid[0].length;
    }

    public boolean isValid(Location loc)
    {
        return (loc.getRow() >= 0 && loc.getRow() < grid.length &&
                loc.getCol() >= 0 && loc.getCol() < grid[0].length);
    }

    public E put(Location loc, E obj)
    {
        if (!isValid(loc))
        {
            throw new RuntimeException("no");
        }
        else
        {
            E returnVal = grid[loc.getRow()][loc.getCol()];
            grid[loc.getRow()][loc.getCol()] = obj;
            return returnVal;
        }
    }

    public E remove(Location loc)
    {
        E returnVal = grid[loc.getRow()][loc.getCol()];
        grid[loc.getRow()][loc.getCol()] = null;
        return returnVal;
    }

    public E get(Location loc)
    {
        return grid[loc.getRow()][loc.getCol()];
    }

    public ArrayList<Location> getOccupiedLocations()
    {
        ArrayList<Location> returnArr = new ArrayList<Location>();
        for (int i = 0; i < grid.length; i++)
        {
            for (int j = 0; j < grid[0].length; j++)
            {
                if (grid[i][j] != null)
                {
                    returnArr.add(new Location(i, j));
                }
            }
        }
        return returnArr;
    }
}
