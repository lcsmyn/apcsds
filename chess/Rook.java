import java.util.*;
import java.awt.*;
public class Rook extends Piece {
    
    public Rook(Color col, String fileName)
    {
        super(col, fileName, 5);
    }

    public ArrayList<Location> destinations()
    {
        ArrayList<Location> dests = new ArrayList<>();
        sweep(dests, Location.NORTH);
        sweep(dests, Location.SOUTH);
        sweep(dests, Location.EAST);
        sweep(dests, Location.WEST);
        return dests;
    }
}
