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
		Card top = piles[index].peek();
		
		return ((card.getRank() == top.getRank()-1) && (card.isRed() != top.isRed()));
	}

	private Stack<Card> removeFaceUpCards(int index)
	{
		Stack<Card> returnValue = new Stack<Card>();
		
		while (piles[index].peek().isFaceUp())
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
		else if (!waste.isEmpty() && !display.isPileSelected())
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
	}

	//precondition:  0 <= index < 7
	//called when given pile is clicked
	public void pileClicked(int index)
	{
		//IMPLEMENT ME
		System.out.println("pile #" + index + " clicked");

		if (display.isWasteSelected() && canAddToPile(getWasteCard(), index))
		{
			piles[index].push(waste.pop());
			display.unselect();
		}

		if (display.isPileSelected())
		{
			display.unselect();
		}
		else if (!piles[index].isEmpty() && !display.isPileSelected())
		{
			display.selectPile(index);
		}
	}
}