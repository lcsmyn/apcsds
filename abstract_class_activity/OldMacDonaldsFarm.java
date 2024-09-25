 
import java.util.ArrayList;

/**
 * Tester class for Old MacDonald
 * 
 * @author Lucas Yuan, Serena Chi
 * @version September 25, 2024
 */
public class OldMacDonaldsFarm
{
    private String farmerName;
    private ArrayList<Animal> farmAnimals;

    /**
     * @postcondition constructs OldMacDonaldsFarm object
     */
    public OldMacDonaldsFarm()
    {
        farmerName = "Old MacDonald";
        farmAnimals = new ArrayList<Animal>();
    }

    /**
     * @postcondition prints out strings with one verse
     * of "Old MacDonald had a farm"
     */
    public void singVerse()
    {
        String phrase1 = farmerName + " had a farm," ;
        String ei = " E-I-E-I-O";
        
        System.out.println(phrase1+ei+" and on his farm he has some "+farmAnimals.get(farmAnimals.size()-1).getCommonName()+"s,"+ei+".");
        for (int i = farmAnimals.size()-1; i >= 0; i--)
        {
            Animal animal = farmAnimals.get(i);
            System.out.println("With a "+animal.speak()+"-"+animal.speak()+" here, and a "
            +animal.speak()+"-"+animal.speak()+" there,");
            System.out.println("Here a "+animal.speak()+", there a "+animal.speak()+", every where a "+animal.speak()+"-"+animal.speak()+",");
        }
        System.out.println(phrase1+ei+".");
        System.out.println();

    }

    /**
     * Main method prints out the lyrics of "Old MacDonald had a farm"
     */
    public static void main (String [ ] args)
    {
        OldMacDonaldsFarm singer = new OldMacDonaldsFarm( );
        singer.farmAnimals.add(new Chicken( ));
        singer.singVerse( );
        singer.farmAnimals.add(new Chick());
        singer.singVerse( );
        singer.farmAnimals.add(new Rooster( ));
        singer.singVerse( );
        singer.farmAnimals.add(new Pig( ));
        singer.singVerse( );
    }
}
