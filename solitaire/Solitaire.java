import java.util.*;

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

	//returns the card on top of the stock,
	//or null if the stock is empty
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

	//returns the card on top of the waste,
	//or null if the waste is empty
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

	//precondition:  0 <= index < 4
	//postcondition: returns the card on top of the given
	//               foundation, or null if the foundation
	//               is empty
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

	//precondition:  0 <= index < 7
	//postcondition: returns a reference to the given pile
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

	private void resetStock()
	{
		while (!waste.isEmpty())
		{
			stock.push(waste.pop());
			stock.peek().turnDown();
		}
	}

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

	//called when the stock is clicked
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

	//called when the waste is clicked
	public void wasteClicked()
	{
		//IMPLEMENT ME
		System.out.println("waste clicked");
		if (display.isWasteSelected())
		{
			display.unselect();
		}
		else if (!waste.isEmpty())
		{
			display.selectWaste();
		}
	}

	//precondition:  0 <= index < 4
	//called when given foundation is clicked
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
		}
		else if (display.isPileSelected())
		{
			Card card = piles[display.selectedPile()].peek();
			if (canAddToFoundation(card, index))
			{
				foundations[index].push(piles[display.selectedPile()].pop());
			}
		}
		display.unselect();
	}

	//precondition:  0 <= index < 7
	//called when given pile is clicked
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
		else if (display.isPileSelected())
		{

			int prevSelect = display.selectedPile();
			Stack<Card> cards = removeFaceUpCards(prevSelect);

			// display.unselect();

			// if ((display.selectedPile() == index) && ((currentPile.isEmpty() && rank == 13)
			// 	|| (rank == currentPile.peek().getRank() - 1)))
			// {
			// 	addToPile(cards, index);
			// }
			if (prevSelect == index)
			{
				display.unselect();
				addToPile(cards, index);
			}
			else if (canAddToPile(cards.peek(), index) && (currentPile.isEmpty() || currentPile.peek().isFaceUp()))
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
		else
		{
			display.selectPile(index);
		}
	}
}