import java.util.*;
import java.awt.*;
public abstract class Player {
    private Board board;
    private String name;
    private Color color;

    public Player(Board myBoard, String myName, Color myColor)
    {
        board = myBoard;
        name = myName;
        color = myColor;
    }

    public abstract Move nextMove();

    public Board getBoard()
    {
        return board;
    }

    public Color getColor()
    {
        return color;
    }

    public String getName()
    {
        return name;
    }
}
