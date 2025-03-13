import java.awt.Color;
public class Tetrad 
{
    private MyBoundedGrid<Block> grid;
    private Block[] arr;

    public Tetrad(MyBoundedGrid<Block> myGrid)
    {
        grid = myGrid;
        int middle = myGrid.getNumRows()/2;
        Location[] locs = new Location[4];

        arr = new Block[4];
        for (int i = 0; i < arr.length; i++)
        {
            arr[i] = new Block();
        }

        int num = (int) (Math.random() * 7);

        if (num == 0)
        {
            setColors(Color.RED);
            locs[0] = new Location(0, middle);
            locs[1] = new Location(1, middle);
            locs[2] = new Location(2, middle);
            locs[3] = new Location(3, middle);
        }
        if (num == 1)
        {
            setColors(Color.GRAY);
            locs[0] = new Location(0, middle-1);
            locs[1] = new Location(0, middle);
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
            locs[0] = new Location(0, middle-1);
            locs[1] = new Location(1, middle-1);
            locs[2] = new Location(2, middle-1);
            locs[3] = new Location(3, middle);
        }
        if (num == 4)
        {
            setColors(Color.PINK);
            locs[0] = new Location(0, middle);
            locs[1] = new Location(1, middle);
            locs[2] = new Location(2, middle);
            locs[3] = new Location(3, middle-1);
        }
        if (num == 5)
        {
            setColors(Color.BLUE);
            locs[0] = new Location(0, middle);
            locs[1] = new Location(1, middle);
            locs[2] = new Location(1, middle-1);
            locs[3] = new Location(0, middle+1);
        }
        if (num == 6)
        {
            setColors(Color.GREEN);
            locs[0] = new Location(0, middle);
            locs[1] = new Location(1, middle);
            locs[2] = new Location(0, middle-1);
            locs[3] = new Location(1, middle+1);
        }
        addToLocations(myGrid, locs);
    }

    private void setColors(Color color)
    {
        for (int i = 0; i < arr.length; i++)
        {
            arr[i].setColor(color);
        }
    }

    private void addToLocations(MyBoundedGrid<Block> grid, Location[] locs)
    {
        this.grid = grid;
        for (int i = 0; i < arr.length; i++)
        {
            arr[i].putSelfInGrid(grid, locs[i]);
        }
    }
}
