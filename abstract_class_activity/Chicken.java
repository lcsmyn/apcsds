/**
 * Creates a chicken class
 * 
 * @author Lucas Yuan
 * @version September 25, 2024
 */
public class Chicken extends Animal {

    /**
     * @postcondition creates a chicken object
     */
    public Chicken()
    {
        this("chicken");
    }

    /**
     * @postcondition an alternate chicken constructor
     */
    public Chicken(String chickenType)
    {
        super("Gallus Gallus Domesticus", chickenType);
    }

    /**
     * @return what the chicken says
     */
    public String speak()
    {
        return "bawk";
    }
}
