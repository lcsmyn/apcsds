import java.util.*;
/**
 * The Tetris class implements the Tetris game in a pop-up window.
 * There are helper methods to determine what happens when certain 
 * keys are pressed and to automatically move pieces down and clear
 * the rows at the bottom.
 * @author Lucas Yuan
 * @version March 19th, 2025
 */
public class Tetris implements ArrowListener
{
    MyBoundedGrid<Block> grid;
    BlockDisplay display; 
    Tetrad activeTetrad;

    /**
     * Constructor for the Tetris class
     */
    public Tetris()
    {
        grid = new MyBoundedGrid<Block>(20, 10);
        display = new BlockDisplay(grid);
        display.setTitle("Tetris");
        display.setArrowListener(this);
        activeTetrad = new Tetrad(grid);
        display.showBlocks();
    }

    /**
     * Implements behavior when up key is pressed
     */
    public void upPressed()
    {
        activeTetrad.rotate();
        display.showBlocks();
    }

    /**
     * Implements behavior when down key is pressed
     */
    public void downPressed()
    {
        activeTetrad.translate(1, 0);
        display.showBlocks();
    }

    /**
     * Implements behavior when left key is pressed
     */
    public void leftPressed()
    {
        activeTetrad.translate(0, -1);
        display.showBlocks();
    }

    /**
     * Implements behavior when right key is pressed
     */
    public void rightPressed()
    {
        activeTetrad.translate(0, 1);
        display.showBlocks();
    }

    /**
     * Implements the automatic behavior of Tetris, such as moving
     * the blocks down and clearing the rows.
     */
    public void play()
    {
        while (true)
        {
            try
            {
                Thread.sleep(1000);
                if (activeTetrad.translate(1, 0) == false)
                {
                    clearCompletedRows();
                    activeTetrad = new Tetrad(grid);
                }
                display.showBlocks();
            }
            catch (InterruptedException e) {}
        }
    }

    /**
     * Checks if row is complete
     * @param row the row to be check to be completed
     * @return whether the row is filled with blocks
     */
    private boolean isCompletedRow(int row)
    {
        ArrayList<Location> occupied = grid.getOccupiedLocations();
        for (int i = 0; i < grid.getNumCols(); i++)
        {
            if (!occupied.contains(new Location(row, i)))
            {
                return false;
            }
        }
        return true;
    }

    /**
     * Clears the row specified and moves all other blocks down
     * @param row the row to clear
     */
    private void clearRow(int row)
    {
        for (int i = 0; i < grid.getNumCols(); i++)
        {
            grid.get(new Location(row, i)).removeSelfFromGrid();
        }
        for (int j = row-1; j >= 0; j--)
        {
            for (int i = 0; i < grid.getNumCols(); i++)
            {
                Block block = grid.get(new Location(j, i));
                if (block != null)
                {
                    block.moveTo(new Location(j+1, i));
                }
            }
        }
    }
    
    /**
     * Clears all completed rows at once.
     */
    private void clearCompletedRows()
    {
        int lastRow = grid.getNumRows() - 1;
        while (isCompletedRow(lastRow))
        {
            clearRow(lastRow);
        }
    }

    /**
     * Plays a game of tetris
     * @param args arguments
     */
    public static void main(String[] args) 
    {
        Tetris t = new Tetris();
        t.play();
    }
}
