import java.awt.*;
import java.util.*;
public class King extends Piece
{
    public King(Color col, String fileName)
    {
        super(col, fileName, 1000);
    }

    public ArrayList<Location> destinations()
    {
        ArrayList<Location> locs = new ArrayList<>();
        for (int i = -1; i < 2; i++)
        {
            for (int j = -1; j < 2; j++)
            {
                Location loc = new Location(getLocation().getRow() + i, getLocation().getCol() + j);
                if (isValidDestination(loc))
                {
                    locs.add(loc);
                }
            }
        }
        return locs;
    }
}
