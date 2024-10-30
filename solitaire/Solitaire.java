import java.util.*;

/**
 * The Solitaire class implements a standard game 
 * in solitaire.  It randomly shuffles the stock
 * deck and deals cards to the piles.  It allows
 * you to move cards to foundation piles by double-clicking
 * automatically.
 * @author Lucas Yuan, skeleton code by Ms. Mittal
 * @date October 24th, 2024
 */
public class Solitaire
{
	public static void main(String[] args)
	{
		new Solitaire();
	}

	private Stack<Card> stock;
	private Stack<Card> waste;
	private Stack<Card>[] foundations;
	private Stack<Card>[] piles;
	private SolitaireDisplay display;

	/**
	 * Constructor for Solitaire class, which 
	 * creates all the piles, foundations, stock,
	 * and waste.  It also randomly creates the stock
	 * and deals the cards to the piles.
	 * @postcondition the game is set up
	 */
	public Solitaire()
	{
		foundations = new Stack[4];
		for (int i = 0; i < 4; i++)
		{
			foundations[i] = new Stack<Card>();
		}

		piles = new Stack[7];
		for (int i = 0; i < 7; i++)
		{
			piles[i] = new Stack<Card>();
		}

		stock = new Stack<Card>();
		waste = new Stack<Card>();
		display = new SolitaireDisplay(this);

		createStock();
		deal();
	}

	/**
	 * @return the card on top of the stock,
	 * or null if the stock is empty
	*/
	public Card getStockCard()
	{
		if (stock.isEmpty())
		{
			return null;
		}
		else
		{
			return stock.peek();
		}
	}

	/**
	 * @return the card on top of the waste,
	 * or null if the waste is empty
	*/
	public Card getWasteCard()
	{
		if (waste.isEmpty())
		{
			return null;
		}
		else
		{
			return waste.peek();
		}
	}
	/**
	 * @precondition:  0 <= index < 4
	 * @postcondition: returns the card on top of the given
	 *               foundation, or null if the foundation
	 *               is empty
	*/
	public Card getFoundationCard(int index)
	{
		if (foundations[index].isEmpty())
		{
			return null;
		}
		else
		{
			return foundations[index].peek();
		}
	}

	/**
	* @precondition:  0 <= index < 7
	* @postcondition: returns a reference to the given pile
	*/
	public Stack<Card> getPile(int index)
	{
		return piles[index];
	}

	private void createStock()
	{
		ArrayList<Card> deck = new ArrayList<Card>();
		
		for (int i = 1; i <= 13; i++)
		{
			deck.add(new Card(i, "h"));
			deck.add(new Card(i, "d"));
			deck.add(new Card(i, "c"));
			deck.add(new Card(i, "s"));
		}

		for (int i = 0; i < 52; i++)
		{
			Random rand = new Random();
			int randint = rand.nextInt(52-i);
			stock.push(deck.get(randint));
			deck.remove(randint);
		}
	}

	/**
	 * Deals cards from the stock to the piles
	 * according to solitaire rules
	 */
	private void deal()
	{
		for (int i = 0; i < 7; i++)
		{
			for (int j = 1; j <= i+1; j++)
			{
				piles[i].push(stock.pop());
			}
			piles[i].peek().turnUp();
		}
	}

	/**
	 * Pushes three cards onto the 
	 * waste pile, while only displaying
	 * the top one.  Called when the stock
	 * is clicked
	 */
	private void dealThreeCards()
	{
		if (stock.size() < 3)
		{
			while (!stock.isEmpty())
			{
				waste.push(stock.pop());
				waste.peek().turnUp();
			}
		}
		else
		{
			for (int i = 0; i < 3; i++)
			{
				waste.push(stock.pop());
				waste.peek().turnUp();
			}
		}
	}

	/**
	 * Puts all of the cards in the waste
	 * back into the stock.
	 * @precondition the stock is empty
	 * @postcondition the waste is empty, all 
	 * 				  of its cards in the stock
	 */
	private void resetStock()
	{
		while (!waste.isEmpty())
		{
			stock.push(waste.pop());
			stock.peek().turnDown();
		}
	}

	/**
	 * @param card to see if it can be added to the pile
	 * @param index which pile to add to
	 * @return if the card can be added to the pile at index
	 */
	private boolean canAddToPile(Card card, int index)
	{
		if (!piles[index].isEmpty())
		{
			Card top = piles[index].peek();
			return ((card.getRank() == top.getRank()-1) && (card.isRed() != top.isRed()));
		}
		else
		{
			return (card.getRank() == 13);
		}
	}

	/**
	 * @param card to see if it can be added to the foundation
	 * @param index which foundation to add to
	 * @returnif the card can be added to the foundation at index
	 */
	private boolean canAddToFoundation(Card card, int index)
	{
		if (foundations[index].isEmpty())
		{
			return (card.getRank() == 1);
		}
		else
		{
			int rank = card.getRank();
			String suit = card.getSuit();
			int foundRank = foundations[index].peek().getRank();
			String foundSuit = foundations[index].peek().getSuit();
			
			return ((suit == foundSuit) && (rank == foundRank + 1));
		}
	}

	/**
	 * @param index the pile to remove from
	 * @return the stack of card created by popping
	 * 		   all the face up cards on that pile
	 */
	private Stack<Card> removeFaceUpCards(int index)
	{
		Stack<Card> returnValue = new Stack<Card>();
		
		while (!piles[index].isEmpty() && piles[index].peek().isFaceUp())
		{
			returnValue.push(piles[index].pop());
		}

		return returnValue;
	}

	private void addToPile(Stack<Card> cards, int index)
	{
		while (!cards.isEmpty())
		{
			piles[index].push(cards.pop());
		}
	}

	/**
	 * Does actions when the stock pile is clicked
	 * such as dealing three cards to the waste
	 * pile.
	 */
	public void stockClicked()
	{
		//IMPLEMENT ME
		System.out.println("stock clicked");
		if (!display.isWasteSelected() && !display.isPileSelected())
		{
			if (stock.isEmpty())
			{
				resetStock();
			}
			else
			{
				dealThreeCards();
			}
		}
	}

	/**
	 * Called when the waste is clicked.  For example,
	 * it can move a card from the waste to the piles
	 */
	public void wasteClicked()
	{
		//IMPLEMENT ME
		System.out.println("waste clicked");
		if (display.isWasteSelected())
		{
			if (!waste.isEmpty())
			{
				Card wasteCard = waste.peek();
				int foundationMatch = -1;
				for (int i = 0; i < 4; i++)
				{
					if (canAddToFoundation(wasteCard, i))
					{
						foundationMatch = i;
					}
				}

				if (foundationMatch > -1)
				{
					foundations[foundationMatch].push(wasteCard);
					waste.pop();
				}
			}
			display.unselect();
		}
		else if (!waste.isEmpty())
		{
			display.selectWaste();
		}
	}

	/**
	 * @param index between 0 and 3 inclusive representing
	 * 				the index of the foundation
	 * Called when foundation is clicked and sometimes moves
	 * a card to the foundation
	 */
	public void foundationClicked(int index)
	{
		//IMPLEMENT ME
		System.out.println("foundation #" + index + " clicked");
		if (display.isWasteSelected())
		{
			Card card = waste.peek();
			if (canAddToFoundation(card, index))
			{
				foundations[index].push(waste.pop());
			}
			display.selectFoundation(index);
		}
		else if (display.isPileSelected() && !piles[display.selectedPile()].isEmpty())
		{
			Card card = piles[display.selectedPile()].peek();
			if (canAddToFoundation(card, index))
			{
				foundations[index].push(piles[display.selectedPile()].pop());
			}
			display.selectFoundation(index);
		}
		else if (display.isFoundationSelected())
		{
			display.unselect();
		}
		else if (!foundations[index].isEmpty())
		{
			display.selectFoundation(index);
		}
	}

	/**
	 * @param index between 0 and 6 inclusive representing
	 * 				index of pile.
	 * Called when the pile is clicked, and sometimes moves to
	 * different piles.
	 */
	public void pileClicked(int index)
	{
		//IMPLEMENT ME
		System.out.println("pile #" + index + " clicked");
		Stack<Card> currentPile = piles[index];

		if (!currentPile.isEmpty() && !currentPile.peek().isFaceUp())
		{
			currentPile.peek().turnUp();
			display.selectPile(index);
		}
		else if (display.isWasteSelected() && canAddToPile(getWasteCard(), index))
		{
			currentPile.push(waste.pop());
			display.unselect();
			display.selectPile(index);
		}
		else if (display.isFoundationSelected() && !foundations[display.selectedFoundation()].isEmpty() && 
				 canAddToPile(getFoundationCard(display.selectedFoundation()), index))
		{
			currentPile.push(foundations[display.selectedFoundation()].pop());
			display.unselect();
		}
		else if (!currentPile.isEmpty() && display.isPileSelected())
		{
			int prevSelect = display.selectedPile();
			Card bottomCard = piles[index].peek();
			Stack<Card> cards = removeFaceUpCards(prevSelect);
			if (!cards.isEmpty())
			{
				Card topCard = cards.peek();
				if (prevSelect == index)
				{
					display.unselect();
					
					int foundationMatch = -1;
					for (int i = 0; i < 4; i++)
					{
						if (canAddToFoundation(bottomCard, i))
						{
							foundationMatch = i;
						}
					}

					if (foundationMatch > -1)
					{
						foundations[foundationMatch].push(bottomCard);
						addToPile(cards, index);
						piles[index].pop();
					}
					else
					{
					addToPile(cards, index);
					}
				}
				else if (canAddToPile(topCard, index) && (currentPile.isEmpty() || currentPile.peek().isFaceUp()))
				{
					addToPile(cards, index);
					display.selectPile(index);
				}
				else
				{
					display.unselect();
					addToPile(cards, prevSelect);
					display.selectPile(index);
				}
			}
		}
		else if (display.isPileSelected())
		{
			int prevSelect = display.selectedPile();
			Stack<Card> cards = removeFaceUpCards(prevSelect);
			if (!cards.isEmpty())
			{
				Card topCard = cards.peek();
				if (canAddToPile(topCard, index))
				{					
					addToPile(cards, index);
					display.selectPile(index);
				}
			}
		}
		else
		{
			display.selectPile(index);
		}
	}
}