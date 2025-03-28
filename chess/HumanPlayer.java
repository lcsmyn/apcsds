import java.awt.*;
import java.util.*;
public class HumanPlayer extends Player {
    private BoardDisplay display;

    public HumanPlayer(Board myBoard, BoardDisplay myBoardDisplay, String myString, Color myColor)
    {
        super(myBoard, myString, myColor);
        display = myBoardDisplay;
    }

    public Move nextMove()
    {
        Move move = display.selectMove();
        ArrayList<Move> moves = getBoard().allMoves(getColor());
        while (!(moves.contains(move)))
        {
            move = display.selectMove();
        }
        return move;
    }
}
