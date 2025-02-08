/**
 * Models hurricane information, including categories.  
 * Works with HurricaneOrganizer, provides object and comparison skeletons.
 * 
 * @author Susan King
 * @version January 17, 2019
 */
public class Hurricane
{
    private int year;
    private String month;
    private int pressure;
    private int speed;
    private String name;
    private int category;

    /**
     * Initializes a Hurricane object with no information.
     */
    public Hurricane( )
    {
        year = 0;
        month = "";
        pressure = 0;
        speed = 0;
        name = "";
    }

    /**
     * Initializes a Hurricane object with historical information.
     * 
     * @param year      year the hurricane took place
     * @param month     month in String format
     * @param pressure  hurricane's pressure
     * @param speed     hurricane's speed in knots
     * @param name      hurricane's name
     */
    public Hurricane(int year, String month, 
    int pressure, int speed, String name)
    {
        this.year = year;
        this.month = month;
        this.pressure = pressure;
        this.speed = speed;
        this.name = name;
        category = determineCategory(speed);
    }

    /**
     * Based upon Saffir/Simpson Hurricane Scale, figures out
     * the category using wind speed in knots.
     * 
     * Use https://en.wikipedia.org/wiki/Saffir%E2%80%93Simpson_scale.
     * 
     * @param knots     wind speed in knots
     * @return Saffir/Simpson Hurricane Scale category
     */
    public int determineCategory(int knots)
    {
        // replace the following line with code
        // that determines the category from speed
        if (speed <= 63)
        {
            return -1;
        }
        else if (speed <= 82)
        {
            return 1;
        }
        else if (speed <= 95)
        {
            return 2;
        }
        else if (speed <= 112)
        {
            return 3;
        }
        else if (speed <= 136)
        {
            return 4;
        }
        else{
            return 5;
        } 
    }

    //Getters

    /**
     * Gets the name.
     * @return the name
     */
    public String getName()
    {
        return name;
    }

    /**
     * Gets the month.
     * @return the month
     */
    public String getMonth()
    {
        return month;
    }

    /**
     * Gets the pressure.
     * @return the pressure
     */
    public int getPressure()
    {
        return pressure;
    }

    /**
     * Gets the speed.
     * @return the speed
     */
    public int getSpeed()
    {
        return speed;
    }

    /**
     * Gets the year.
     * @return the year
     */
    public int getYear()
    {
        return year;
    }

    /**
     * Gets the category.
     * @return the category
     */
    public int getCategory()
    {
        return category;
    }

    /**
     * Prints the string representation of the hurricane object
     */
    public void print()
    {
        System.out.println(toString());
    }

    /**
     * Turns fields of the hurricane into an easy-to-read string format
     * @return string form of the hurricane
     */
    public String toString()
    {
        return String.format("%-4d %-5s %-15s %-5d %5d %5d ", 
               year, month, name, category, speed, pressure);
    }

    /**
     * Coompares year to another hurricane.
     * @param h the other hurricane
     * @return positive integer if this hurricane was in a later year, a negative
     * integer if this hurricane was in an earlier year, and 0 if they were in the
     * same year.
     */
    public int compareYearTo(Hurricane h)
    {
        return year - h.year;
    }

    /**
     * Coompares name to another hurricane.
     * @param h the other hurricane
     * @return positive integer if this hurricane is alphabetically ahead of the other
     * hurricane, a negative integer if this hurricane is alphabetically before the other
     * hurricane, and 0 if the two hurricanes have the same name.
     */
    public int compareNameTo(Hurricane h)
    {
        return name.compareTo(h.name);
    }

    /**
     * Coompares pressure to another hurricane.
     * @param h the other hurricane
     * @return positive integer if this hurricane has higher pressure than the other
     * hurricane, a negative integer if this hurricane has lower pressure than the other
     * hurricane, and 0 if the two hurricanes have the same pressure.
     */
    public int comparePressureTo(Hurricane h)
    {
        return pressure - h.pressure;
    }

    /**
     * Coompares speed to another hurricane.
     * @param h the other hurricane
     * @return positive integer if this hurricane has higher speed than the other
     * hurricane, a negative integer if this hurricane has lower speed than the other
     * hurricane, and 0 if the two hurricanes have the same speed.
     */
    public int compareSpeedTo(Hurricane h)
    {
        return speed - h.speed;
    }

    /**
     * Coompares pressure to another hurricane.
     * @param h the other hurricane
     * @return positive integer if this hurricane has higher category than the other
     * hurricane, a negative integer if this hurricane has lower category than the other
     * hurricane, and 0 if the two hurricanes have the same category.
     */
    public int compareCategoryTo(Hurricane h)
    {
        return category - h.category;
    }
}
