import java.awt.Color;
import java.util.*;
import java.util.concurrent.Semaphore;
/**
 * The Tetrad class implements the four-block structure
 * known as a tetrad.  The tetrad can move, rotate, and stack
 * on other tetrads.
 */
public class Tetrad 
{
    private MyBoundedGrid<Block> grid;
    private Block[] arr;
    private Semaphore lock;

    /**
     * Constructs the tetrad class.
     * @param myGrid the grid the tetrad is on
     */
    public Tetrad(MyBoundedGrid<Block> myGrid)
    {
        grid = myGrid;
        int middle = myGrid.getNumCols()/2;
        Location[] locs = new Location[4];
        lock = new Semaphore(1, true);

        arr = new Block[4];
        for (int i = 0; i < arr.length; i++)
        {
            arr[i] = new Block();
        }

        int num = (int) (Math.random() * 7);

        if (num == 0)
        {
            setColors(Color.RED);
            locs[1] = new Location(0, middle);
            locs[0] = new Location(1, middle);
            locs[2] = new Location(2, middle);
            locs[3] = new Location(3, middle);
        }
        if (num == 1)
        {
            setColors(Color.GRAY);
            locs[1] = new Location(0, middle-1);
            locs[0] = new Location(0, middle);
            locs[2] = new Location(0, middle+1);
            locs[3] = new Location(1, middle);
        }
        if (num == 2)
        {
            setColors(Color.CYAN);
            locs[0] = new Location(0, middle-1);
            locs[1] = new Location(0, middle);
            locs[2] = new Location(1, middle-1);
            locs[3] = new Location(1, middle);
        }
        if (num == 3)
        {
            setColors(Color.YELLOW);
            locs[1] = new Location(0, middle-1);
            locs[2] = new Location(1, middle-1);
            locs[0] = new Location(2, middle-1);
            locs[3] = new Location(2, middle);
        }
        if (num == 4)
        {
            setColors(Color.PINK);
            locs[1] = new Location(0, middle);
            locs[2] = new Location(1, middle);
            locs[0] = new Location(2, middle);
            locs[3] = new Location(2, middle-1);
        }
        if (num == 5)
        {
            setColors(Color.BLUE);
            locs[1] = new Location(0, middle);
            locs[0] = new Location(1, middle);
            locs[2] = new Location(1, middle-1);
            locs[3] = new Location(0, middle+1);
        }
        if (num == 6)
        {
            setColors(Color.GREEN);
            locs[1] = new Location(0, middle);
            locs[0] = new Location(1, middle);
            locs[2] = new Location(0, middle-1);
            locs[3] = new Location(1, middle+1);
        }
        addToLocations(myGrid, locs);
    }

    /**
     * Helper method to set all the blocks of the tetrad
     * to a certain color.
     * @param color the color to set the blocks to 
     */
    private void setColors(Color color)
    {
        for (int i = 0; i < arr.length; i++)
        {
            arr[i].setColor(color);
        }
    }

    /**
     * Adds all the blocks in the tetrad to the grid with given locations
     * @param grid the grid to add to
     * @param locs the locations of the additions
     */
    private void addToLocations(MyBoundedGrid<Block> grid, Location[] locs)
    {
        this.grid = grid;
        for (int i = 0; i < arr.length; i++)
        {
            arr[i].putSelfInGrid(grid, locs[i]);
        }
    }

    /**
     * Removes and returns blocks in the tetrad
     * @return the original locations of the blocks in grid
     */
    private Location[] removeBlocks()
    {
        Location[] locs = new Location[4];
        for (int i = 0; i < arr.length; i++)
        {
            locs[i] = arr[i].getLocation();
            arr[i].removeSelfFromGrid();
        }
        return locs;
    }

    /**
     * Checks if all the locations in locs in gr are valid and empty
     * @param gr grid to be checked
     * @param locs the locations to be checked
     * @return whether all the locations are valid and empty
     */
    private boolean areEmpty(MyBoundedGrid<Block> gr, Location[] locs)
    {
        ArrayList<Location> occupied = gr.getOccupiedLocations();
        for (int i = 0; i < locs.length; i++)
        {
            if (!gr.isValid(locs[i]) || occupied.contains(locs[i]))
            {
                return false;
            }
        }
        return true;
    }

    /**
     * Translates the tetrad by a certain amount of rows and columns
     * @param deltaRow the number of rows to translate by
     * @param deltaCol the number of cols to translate by
     * @return whether the tetrad can be translated by that amount
     */
    public boolean translate(int deltaRow, int deltaCol)
    {
        try
        {
            lock.acquire();
            Location[] newLocs = new Location[4];
            Location[] oldLocs = new Location[4];
            for (int i = 0; i < newLocs.length; i++)
            {
                oldLocs[i] = arr[i].getLocation();
                newLocs[i] = new Location(oldLocs[i].getRow()+deltaRow, oldLocs[i].getCol()+deltaCol);
            }
            removeBlocks();
            if (areEmpty(grid, newLocs))
            {
                addToLocations(grid, newLocs);
                return true;
            }
            else
            {
                addToLocations(grid, oldLocs);
                return false;
            }
        }
        catch (InterruptedException e)
        {
            return false;
        }
        finally
        {
            lock.release();
        }
    }

    /**
     * Rotates the block by 90 degrees clockwise
     * @return whether the block can be rotated
     */
    public boolean rotate()
    {
        try
        {
            lock.acquire();
            Location[] newLocs = new Location[4];
            Location[] oldLocs = new Location[4];
            for (int i = 0; i < oldLocs.length; i++)
            {
                oldLocs[i] = arr[i].getLocation();
            }
            for (int i = 0; i < newLocs.length; i++)
            {
                int row0 = oldLocs[0].getRow();
                int col0 = oldLocs[0].getCol();
                newLocs[i] = new Location(row0-col0+oldLocs[i].getCol(), row0+col0-oldLocs[i].getRow());
            }
            removeBlocks();
            if (areEmpty(grid, newLocs))
            {
                addToLocations(grid, newLocs);
                return true;
            }
            else
            {
                addToLocations(grid, oldLocs);
                return false;
            }
        }
        catch (InterruptedException e)
        {
            return false;
        }
        finally
        {
            lock.release();
        }
    }
}
