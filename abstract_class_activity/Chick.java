/**
 * Creates a chick class
 * 
 * @author Lucas Yuan
 * @version September 25, 2024
 */
public class Chick extends Chicken{
    
    /**
     * @postcondition creates a chicken object
     */
    public Chick() 
    {
        super("chick");
    }

    /**
     * @return what the chick says
     */
    public String speak()
    {
        return "peep";
    }
}
