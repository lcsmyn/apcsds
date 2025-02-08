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
     * Comment this method.
     */
    public String getName()
    {
        // replace the following line
        return name;
    }

    /**
     * Comment this method.
     */
    public String getMonth()
    {
        // replace the following line
        return month;
    }

    /**
     * Comment this method.
     */
    public int getPressure()
    {
        // replace the following line
        return pressure;
    }

    /**
     * Comment this method.
     */
    public int getSpeed()
    {
        // replace the following line
        return speed;
    }

    /**
     * Comment this method.
     */
    public int getYear()
    {
        // replace the following line
        return year;
    }

    /**
     * Comment this method.
     */
    public int getCategory()
    {
        // replace the following line
        return category;
    }

    /**
     * Comment this method even though you did not write it.
     */
    public void print()
    {
        System.out.println(toString());
    }

    /**
     * Alter code a bit then comment this method even though you did not write it.
     */
    public String toString()
    {
        return String.format("%-4d %-5s %-15s %-5d %5d %5d ", 
               year, month, name, category, speed, pressure);
    }

    /**
     * Comment this method.
     */
    public int compareYearTo(Hurricane h)
    {
        // replace the following line
        return year - h.year;
    }

    /**
     * Comment this method.
     */
    public int compareNameTo(Hurricane h)
    {
        // replace the following line
        return name.compareTo(h.name);
    }

    /**
     * Comment this method.
     */
    public int comparePressureTo(Hurricane h)
    {
        // replace the following line
        return pressure - h.pressure;
    }

    /**
     * Comment this method.
     */
    public int compareSpeedTo(Hurricane h)
    {
        // replace the following line
        return speed - h.speed;
    }

    /**
     * Comment this method.
     */
    public int compareCategoryTo(Hurricane h)
    {
        // replace the following line
        return category - h.category;
    }
}
