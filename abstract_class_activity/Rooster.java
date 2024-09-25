/**
 * Creates a rooster class
 * 
 * @author Lucas Yuan
 * @version September 25, 2024
 */
public class Rooster extends Chicken {
    
    /**
     * @postcondition creates a rooster class
     */
    public Rooster() 
    {
        super("rooster");
    }

    /**
     * @return what the rooster says
     */
    public String speak() 
    {
        return "cock-a-doodle-do";
    }

}
