/**
 * Creates a pig class
 * 
 * @author Lucas Yuan
 * @version September 25, 2024
 */
public class Pig extends Animal{

    /**
     * @postcondition creates a pig object
     */
    public Pig()
    {
        super("Sus scrofa domesticus", "Domesticated Pig");
    }

    /**
     * @return what the pig says
     */
    public String speak()
    {
        return "oink";
    }
}
