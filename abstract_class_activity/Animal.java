/* The Animal abstract class provides a template for
 * different types of animals, and it has fields
 * for each animal's common name and Latin name
 * 
 * @version September 23, 2024
 * @author Lucas Yuan
*/
public abstract class Animal implements Comparable<Animal> {
    private String latinName;
    private String commonName;

    public Animal(String myLatinName, String myCommonName)
    {
        latinName = myLatinName;
        commonName = myCommonName;
    }

    /*
     * @return Latin name of the animal
     */
    public String getLatinName() 
    {
        return latinName;
    }

    /*
     * @param the new Latin name of the animal
     */
    public void setLatinName(String newLatinName)
    {
        latinName = newLatinName;
    }

    /*
     * @return the common name of the animal
     */
    public String getCommonName()
    {
        return commonName;
    }

    /*
     * @param the common name of the animal
     */
    public void setCommonName(String newCommonName)
    {
        commonName = newCommonName;
    }

    public abstract String speak();

    /*
     * @param obj another Animal object
     * @return -1 if this has less characters than obj
     * 0 if they are equal, 1 if this has more letters
     * than obj
     */
    public int compareTo(Animal obj)
    {
        return commonName.compareTo(obj.getCommonName());
    }
}
