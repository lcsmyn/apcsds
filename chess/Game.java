import java.awt.*;
public class Game 
{
    private static void nextTurn(Board board, BoardDisplay display, Player player)
    {
        display.setTitle(player.getName());
        Move move = player.nextMove();
        board.executeMove(move);
        display.clearColors();
        display.setColor(move.getSource(), Color.YELLOW);
        display.setColor(move.getDestination(), Color.YELLOW);
        try
        {
            Thread.sleep(500);
        }
        catch (InterruptedException e) {}
    }

    private static void play(Board board, BoardDisplay display, Player white, Player black)
    {
        while (true)
        {
            nextTurn(board, display, white);
            nextTurn(board, display, black);
        }
    }
    public static void main(String[] args) 
    {
        Board board = new Board();

        Piece blackKing = new King(Color.BLACK, "black_king.gif");
        blackKing.putSelfInGrid(board, new Location(0, 4));
        Piece whiteKing = new King(Color.WHITE, "white_king.gif");
        whiteKing.putSelfInGrid(board, new Location(7, 4));

        Piece blackRook1 = new Rook(Color.BLACK, "black_rook.gif");
        Piece blackRook2 = new Rook(Color.BLACK, "black_rook.gif");
        blackRook1.putSelfInGrid(board, new Location(0, 0));
        blackRook2.putSelfInGrid(board, new Location(0, 7));
        Piece whiteRook1 = new Rook(Color.WHITE, "white_rook.gif");
        Piece whiteRook2 = new Rook(Color.WHITE, "white_rook.gif");
        whiteRook1.putSelfInGrid(board, new Location(7, 0));
        whiteRook2.putSelfInGrid(board, new Location(7, 7));

        BoardDisplay display = new BoardDisplay(board);
        Player vihaan = new RandomPlayer(board, "Vihaan", Color.WHITE);
        // for (Location loc : blackKing.destinations())
        // {
        //     display.setColor(loc, Color.YELLOW);
        // }
        // for (Location loc : blackRook1.destinations())
        // {
        //     display.setColor(loc, Color.YELLOW);
        // }
        Player aarav = new HumanPlayer(board, display, "Aarav", Color.BLACK);
        play(board, display, vihaan, aarav);
    }
}
