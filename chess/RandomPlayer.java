import java.awt.*;
import java.util.*;
public class RandomPlayer extends Player {
    
    public RandomPlayer(Board myBoard, String myName, Color myColor)
    {
        super(myBoard, myName, myColor);
    }
    
    public Move nextMove()
    {
        ArrayList<Move> moves = getBoard().allMoves(getColor());
        return moves.get((int) (Math.random() * moves.size()));
    }

    
}
