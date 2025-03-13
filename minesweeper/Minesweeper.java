
/**
 * Minesweeper encapsulates the Minesweeper game.
 * 
 * This is where student code goes
 * 
 * @author Mr. Page
 * @author Alexandra Michael modified for Checkstyle
 * @author Susan King modified for comments and moves Main class to main method
 *                    in this class
 * @version May 23, 2022
 */
public class Minesweeper
{
    // constants for the size of the field, can be deleted if using default constructor
    private static final int GRID_ROWS = 9;
    private static final int GRID_COLS = 9;
    private static final int NUM_MINES = 10;
    
    // references to the model and the view
    private MinefieldDisplay theDisplay;
    private Minefield theField;

    private boolean timerStarted;

    /**
     * Initializes the default Minesweeper game.
     */
    public Minesweeper()
    {
        // construct the grid and the display
        theField = new Minefield();
        theDisplay = new MinefieldDisplay(this, theField);
        // set up the mines
        setMines(NUM_MINES);

        timerStarted = false;
        theDisplay.startTimer();
    }

    /**
     * Handles button presses.  This method is called whenever the user 
     * selects and clicks on a location within the mine field 
     * that has not been previously selected.
     * 
     * The view actionPerformed method calls this method and 
     * passes the row and col information as int values
     * 
     * @param row   the row the cursor was on when a button was pressed
     * @param col   the column the cursor was on when a button was pressed
     * @param rightButton   true if the right button is pressed; otherwise, 
     *                      false
     */
    public void pressed(int row, int col, boolean rightButton)
    {
        System.out.println("row = " + row + " column = " + col + " rightButton = " + rightButton);
        if (!rightButton)
        {
            if (theField.isMine(row, col))
            {
                theDisplay.showAll();
                theDisplay.setFace("frowny.gif");
            }
            else
            {
                int mines = countMines(row, col);
                if (mines == 0)
                {
                    scanField(row, col);
                }
                else
                {
                    theField.markVisited(row, col);
                    theDisplay.setText(row, col, mines);
                }
                theDisplay.update();
            }
        }
        else
        {
            if (theDisplay.getText(row, col).equals("F"))
            {
                theDisplay.setText(row, col, "");
            }
            else
            {
                theDisplay.setText(row, col, "F");
            }
            theDisplay.update();
        }
    }

    /**
     * Recursively scans the field and reveals all squares that do not contain mines.
     * Additionally, it labels the squares adjacent to mines with the number of mines 
     * adjacent.
     * 
     * @param row   the row of the cell to be processed
     * @param col   the column of the cell to be processed
     */
    public void scanField(int row, int col)
    {
        theField.markVisited(row, col);
        theDisplay.setText(row, col, countMines(row, col));
        for (int i = -1; i < 2; i++)
        {
            for (int j = -1; j < 2; j++)
            {
                if (theField.isValid(row + i, col + j) &&
                    (i != 0 || j != 0) && 
                    !theField.isMine(row + i, col + j) && 
                    !theField.isVisited(row + i, col + j))
                {
                    int mines = countMines(row + i, col + j);
                    if (mines == 0)
                    {
                        scanField(row + i, col + j);
                    }
                    else
                    {
                        theField.markVisited(row + i, col + j);
                        theDisplay.setText(row + i, col + j, mines);
                    }
                }
            }
        }
    }

    /**
     * Sets up the mine field in a random pattern.
     * 
     * @param numMines  the number of mines that the user wants set up.
     */
    public void setMines(int numMines)
    {
        // distribute numMines uniformily around the grid
        for (int i = 0; i < numMines; i++)
        {
            int randRow = (int) (Math.random() * GRID_ROWS);
            int randCol = (int) (Math.random() * GRID_COLS);
            while (theField.isMine(randRow, randCol))
            {
                randRow = (int) (Math.random() * GRID_ROWS);
                randCol = (int) (Math.random() * GRID_COLS);
            }
            theField.add(randRow, randCol);
        }
    }

    /**
     * Counts the number of mines adjacent to a given location.
     * 
     * @param row   the row of the cell in which adjacent mines are being counted
     * @param col   the column of the cell in which adjacent mines are being counted
     * @return the number of mines adjacent to the given location
     */
    public int countMines(int row, int col)
    {
        int num = 0;
        for (int i = -1; i < 2; i++)
        {
            for (int j = -1; j < 2; j++)
            {
                if (theField.isValid(row + i, col + j) && 
                    (i != 0 || j != 0) && 
                    theField.isMine(row + i, col + j))
                {
                    num++;
                }
            }
        }
        return num;
    }  

    /**
     * Starts the game Minesweeper.
     * 
     * @param args  information from the command line
     */
    public static void main(String[] args)
    {
        Minesweeper gameMaster = new Minesweeper();
    }
}
