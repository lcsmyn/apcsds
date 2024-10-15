/**
 * This implements the card class for solitaire, which
 * contains the card's rank, suit, and whether it is face up
 * It contains getters for all of these fields, and it
 * also has a method that returns the path of the image
 * to be displayed as the card in the GUI
 * @author Lucas Yuan
 * @version October 11th, 2024
 */
public class Card {
    private int rank;
    private String suit;
    private boolean isFaceUp;

    /**
     * constructor for Card class
     * @param myRank the rank of the card
     * @param mySuit the suit of the card
     */
    public Card(int myRank, String mySuit)
    {
        rank = myRank;
        suit = mySuit;
        isFaceUp = false; // all cards are initially
                          // face down
    }

    /**
     * @return the rank of the card
     */
    public int getRank()
    {
        return rank;
    }

    /**
     * @return the suit of the card
     */
    public String getSuit()
    {
        return suit;
    }

    /**
     * @return if the card is red, equivalent to 
     *         if the suit is diamonds or hearts
     */
    public boolean isRed()
    {
        return (suit.equals("d") || suit.equals("h"));
    }

    /**
     * @return if the card is face up
     */
    public boolean isFaceUp()
    {
        return isFaceUp;
    }

    /**
     * turns the card face up
     */
    public void turnUp()
    {
        isFaceUp = true;
    }

    /**
     * turns the card face down
     */
    public void turnDown()
    {
        isFaceUp = false;
    }

    /**
     * @return the filename for the image of the card
     *         where ace is a, ten is t, jack is j,
     *         queen is q, and king is k, and the
     *         other ranks are just their numbers
     *         followed by the suit of the card
     */
    public String getFileName()
    {
        if (!isFaceUp)
        {
            return "/Users/lucas/apcsds/solitaire/cards/backapcsds.gif";
        }

        else if (rank == 1)
        {
            return "/Users/lucas/apcsds/solitaire/cards/a" + suit + ".gif";
        }

        else if (rank == 10)
        {
            return "/Users/lucas/apcsds/solitaire/cards/t" + suit + ".gif";
        }

        else if (rank == 11)
        {
            return "/Users/lucas/apcsds/solitaire/cards/j" + suit + ".gif";
        }

        else if (rank == 12)
        {
            return "/Users/lucas/apcsds/solitaire/cards/q" + suit + ".gif";
        }

        else if (rank == 13)
        {
            return "/Users/lucas/apcsds/solitaire/cards/k" + suit + ".gif";
        }

        else
        {
            return "/Users/lucas/apcsds/solitaire/cards/" + rank + suit + ".gif";
        }
    }
}
