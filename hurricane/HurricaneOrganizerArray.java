import java.io.*;
import java.util.*;

/**
 * Models hurricane information, works with Hurricane class
 * and the user to manipulate an array of hurricane data.
 * 
 * Data came from http://www.aoml.noaa.gov/hrd/tcfaq/E23.html except for 2018.
 * 2018 data came from https://en.wikipedia.org/wiki/2018_Atlantic_hurricane_season.
 *
 * @author Susan King 
 * @version January 17, 2019
 * @version February 10, 2020 Polished code via variable names
 */
public class HurricaneOrganizerArray
{
    private Hurricane[] hurricanes;

    /**
     * Creates an instance of a class to organize hurricanes, with the array of
     * hurricanes taken from a file.
     * @param filename the file to be read
     * @throws IOException  if file with the hurricane information cannot be found
     */
    public HurricaneOrganizerArray(String filename) throws IOException
    {
        readFile(filename);
    }

    /**
     * Finds number of hurricanes contained within the file.
     * @param filename the file to read for hurricane data
     * @return number of hurricanes found in file
     * @throws IOException  if file with the hurricane information cannot be found
     */
    private static int determineFileLength(String filename) throws IOException
    {
        Scanner inFile = new Scanner(new File(filename));
        int counter = 0;

        while(inFile.hasNextLine())
        {
            counter++;
            inFile.nextLine();
        }
        inFile.close();
        return counter;
    }

    /**
     * Reads hurricane information and puts it into an array of hurricanes which is
     * a field.
     * @param filename the name of the file
     * @throws IOexception if file with hurricane information cannot be found
     */
    public void readFile(String filename) throws IOException
    {
        hurricanes = new Hurricane [determineFileLength(filename)];
        int hurYear, hurPressure, hurSpeed;
        String hurName, hurMonth;
        Scanner inFile = new Scanner(new File(filename));

        for(int i = 0; i < hurricanes.length; i++)
        {
            hurYear = inFile.nextInt();
            hurMonth = inFile.next();
            hurPressure = inFile.nextInt();
            hurSpeed = inFile.nextInt();
            String tempName = inFile.nextLine();
            hurName = "";
            for(int k = 0; k < tempName.length(); k++)
            {
                char c = tempName.charAt(k);
                if(('a' <= c && c <= 'z') || ('A' <= c && c <='Z'))
                    hurName += c;
            }
            Hurricane h = new Hurricane(hurYear, hurMonth, hurPressure, hurSpeed, hurName);
            hurricanes [i] = h;
        }
        inFile.close();
    }

    /**
     * Finds the maximum wind speed in the stored hurricanes.
     * @return the maximum wind speed
     */
    public int findMaxWindSpeed()
    {
        if (hurricanes.length == 0)
        {
            return 0;
        }
        else
        {
            int maxSpeed = hurricanes[0].getSpeed();
            for (int i = 1; i < hurricanes.length; i++)
            {
                int speed = hurricanes[i].getSpeed();
                if (speed > maxSpeed)
                {
                    maxSpeed = speed;
                }
            }
            return maxSpeed;
        }
    }

    /**
     * Finds the maximum pressure in the stored hurricanes.
     * @return the maximum pressure
     */
    public int findMaxPressure()
    {
        if (hurricanes.length == 0)
        {
            return 0;
        }
        else
        {
            int maxPressure = hurricanes[0].getPressure();
            for (int i = 1; i < hurricanes.length; i++)
            {
                int pressure = hurricanes[i].getPressure();
                if (pressure > maxPressure)
                {
                    maxPressure = pressure;
                }
            }
            return maxPressure;
        }
    }

    /**
     * Finds the minimum wind speed in the stored hurricanes.
     * @return the minimum wind speed
     */
    public int findMinWindSpeed()
    {
        if (hurricanes.length == 0)
        {
            return 0;
        }
        else
        {
            int minSpeed = hurricanes[0].getSpeed();
            for (int i = 1; i < hurricanes.length; i++)
            {
                int speed = hurricanes[i].getSpeed();
                if (speed < minSpeed)
                {
                    minSpeed = speed;
                }
            }
            return minSpeed;
        }
    }

    /**
     * Finds the minimum pressure in the stored hurricanes.
     * @return the minimum pressure
     */
    public int findMinPressure( )
    {
        if (hurricanes.length == 0)
        {
            return 0;
        }
        else
        {
            int minPressure = hurricanes[0].getPressure();
            for (int i = 1; i < hurricanes.length; i++)
            {
                int pressure = hurricanes[i].getPressure();
                if (pressure < minPressure)
                {
                    minPressure = pressure;
                }
            }
            return minPressure;
        }
    }

    /**
     * Finds the average wind speed.
     * @return the average wind speed
     */
    public double calculateAverageWindSpeed()
    {
        int sum = 0;
        for (int i = 0; i < hurricanes.length; i++)
        {
            sum += hurricanes[i].getSpeed();
        }
        return ( (double) sum)/hurricanes.length;
    }

    /**
     * Finds the average pressure.
     * @return the average pressure
     */
    public double calculateAveragePressure()
    {
        int sum = 0;
        for (int i = 0; i < hurricanes.length; i++)
        {
            sum += hurricanes[i].getPressure();
        }
        return ( (double) sum)/hurricanes.length;
    }

    /**
     * Finds the average category.
     * @return the average category
     */
    public double calculateAverageCategory()
    {
        int sum = 0;
        for (int i = 0; i < hurricanes.length; i++)
        {
            sum += hurricanes[i].getCategory();
        }
        return ( (double) sum)/hurricanes.length;
    }

    /**
     * Sorts ascending based upon the hurricanes' years,
     * The algorithm is selection sort.
     */
    public void sortYears()
    {
        for (int i = 0; i < hurricanes.length-1; i++)
        {
            int minIndex = i;
            for (int j = i+1; j < hurricanes.length; j++)
            {
                if (hurricanes[j].getYear() < hurricanes[minIndex].getYear())
                {
                    minIndex = j;
                }
            }
            Hurricane temp = hurricanes[minIndex];
            hurricanes[minIndex] = hurricanes[i];
            hurricanes[i] = temp;
        }
    }

    /**
     * Lexicographically sorts hurricanes based on the hurricanes' name, 
     * using insertion sort.
     */
    public void sortNames()
    {
        for (int i = 1; i < hurricanes.length; i++)
        {
            Hurricane temp = hurricanes[i];
            int index = i-1;
            while (index >= 0 && temp.getName().compareTo(hurricanes[index].getName()) > 0)
            {
                hurricanes[index+1] = hurricanes[index];
                index--;
            }
            hurricanes[index+1] = temp;
        }
    }

    /**
     * Sorts descending based upon the hurricanes' categories,
     * using selection sort.
     */
    public void sortCategories()
    {
        for (int i = 0; i < hurricanes.length-1; i++)
        {
            int maxIndex = i;
            for (int j = i+1; j < hurricanes.length; j++)
            {
                if (hurricanes[j].getCategory() > hurricanes[maxIndex].getCategory())
                {
                    maxIndex = j;
                }
            }
            Hurricane temp = hurricanes[maxIndex];
            hurricanes[maxIndex] = hurricanes[i];
            hurricanes[i] = temp;
        }
    }  

    /**
     * Sorts descending based upon pressures using a non-recursive merge sort.
     */
    public void sortPressures()
    {
        for (int i = 1; i < hurricanes.length; i *= 2)
        {
            int j = 2*i-1;
            while (j < hurricanes.length)
            {
                mergeDescendingPressure(j-2*i+1, j-i, j);
                j += 2*i;
            }
            if (j-i < hurricanes.length-1)
            {
                mergeDescendingPressure(j-2*i+1, j-i, hurricanes.length-1);
            }
        }
    }

    /**
     * Helper method to merge two sorted segments of hurricanes together.
     * 
     * @param start starting index of first segment
     * @param mid ending index of first segment (included in first)
     * @param end ending index of second segment
     */
    private void mergeDescendingPressure(int start, int mid, int end)
    {
        Hurricane[] temp = new Hurricane[end-start+1];
        int i = start;
        int j = mid+1;
        for (int k = 0; k < end-start+1; k++)
        {
            if (i <= mid && (j > end || (hurricanes[i].getPressure() > hurricanes[j].getPressure())))
            {
                temp[k] = hurricanes[i];
                i++;
            }
            else
            {
                temp[k] = hurricanes[j];
                j++;
            }
        }
        for (int k = 0; k < end-start+1; k++)
        {
            hurricanes[k+start] = temp[k];
        }
    }
    
    /**
     * Sorts descending a portion of array based upon pressure, 
     * using selection sort.
     * 
     * @param   start   the first index to start the sort
     * @param   end     one past the last index to sort; hence, end position
     *                  is excluded in the sort
     */
    private void sortPressuresHelper(int start, int end)
    {
        for (int i = 0; i < end-1; i++)
        {
            int maxIndex = i;
            Hurricane temp = hurricanes[i];
            for (int j = i+1; j < end; j++)
            {
                if (hurricanes[j].getPressure() > temp.getPressure())
                {
                    maxIndex = j;
                }
            }
            hurricanes[i] = hurricanes[maxIndex];
            hurricanes[maxIndex] = temp;
        }
    }

    /**
     * Sorts ascending based upon wind speeds using a recursive merge sort. 
     */
    public void sortWindSpeeds(int low, int high)
    {
        if (low < high)
        {
            int mid = (low+high)/2;
            sortWindSpeeds(low, mid);
            sortWindSpeeds(mid+1, high);
            mergeWindSpeedsSortHelper(low, mid, high);
        }
    }

    /**
     * Merges two consecutive parts of an array, using wind speed as a criteria
     * and a temporary array.  The merge results in an ascending sort between
     * the two given indices.
     * 
     * @precondition the two parts are sorted ascending based upon wind speed
     * 
     * @param low   the starting index of one part of the array.
     *              This index is included in the first half.
     * @param mid   the starting index of the second part of the array.
     *              This index is included in the first half.
     * @param high  the ending index of the second part of the array.  
     *              This index is included in the merge.
     */
    private void mergeWindSpeedsSortHelper(int low, int mid, int high)
    {
        Hurricane[] temp = new Hurricane[high-low+1];
        int i = low;
        int j = mid+1;
        for (int k = 0; k < high-low+1; k++)
        {
            if (i <= mid && (j > high || (hurricanes[i].getSpeed() < hurricanes[j].getSpeed())))
            {
                temp[k] = hurricanes[i];
                i++;
            }
            else
            {
                temp[k] = hurricanes[j];
                j++;
            }
        }
        for (int k = 0; k < high-low+1; k++)
        {
            hurricanes[k+low] = temp[k];
        }    
    }

    /**
     * Sequential search for all the hurricanes in a given year.
     * 
     * @param   year
     * @return  an array of objects in Hurricane that occured in
     *          the parameter year
     */
    public Hurricane [] searchYear(int year)
    {
        int counter = 0;

        for (int i = 0; i < hurricanes.length; i++)
        {
            if (hurricanes[i].getYear() == year)
            {
                counter++;
            }
        }

        Hurricane[] matches = new Hurricane[counter];

        int index = 0;
        for (int i = 0; i < hurricanes.length; i++)
        {
            Hurricane curr = hurricanes[i];
            if (curr.getYear() == year)
            {
                matches[index] = curr;
                index++;
            }
        }

        return matches;
    }     

    /**
     * Binary search for a hurricane name.
     * 
     * @param  name   hurricane name being search
     * @return a Hurricane array of all objects in hurricanes with specified name. 
     *         Returns null if there are no matches
     */
    public Hurricane[ ] searchHurricaneName(String name)
    {
        sortNames();
        return searchHurricaneNameHelper(name, 0, hurricanes.length - 1);
    }

    /**
     * Recursive binary search for a hurricane name.  This is the helper
     * for searchHurricaneName.
     * 
     * @precondition  the array must be presorted by the hurricane names
     * 
     * @param   name  hurricane name to search for
     * @param   low   the smallest index that needs to be checked
     * @param   high  the highest index that needs to be checked
     * @return  a Hurricane array of all Hurricane objects with a specified name. 
     *          Returns null if there are no matches
     */
    private Hurricane[] searchHurricaneNameHelper(String name, int low , int high)
    {
        if (low > high)
        {
            Hurricane[] empty = {new Hurricane(0, "N/A", 0, 0, "Not Found")};
            return empty;
        }

        int mid = (low+high)/2;
        int compare = name.compareTo(hurricanes[mid].getName());
        if (compare == 0)
        {
            return retrieveMatchedNames(name, mid);
        }
        else if (compare > 0)
        {
            return searchHurricaneNameHelper(name, low, mid-1);
        }
        else
        {
            return searchHurricaneNameHelper(name, mid+1, high);
        }
    }

    /**
     * Supports Binary Search method to get the full range of matches.
     * 
     * @precondition  the array must be presorted by the hurricane names
     * 
     * @param   name hurricane name being search for
     * @param   index  the index where a match was found
     * @return  a Hurricane array with objects from hurricanes with specified name. 
     *          Returns null if there are no matches
     */
    private Hurricane[] retrieveMatchedNames(String name, int index)
    {
        int down = index;
        int up = index;
        while (down > -1 && hurricanes[down].getName().equals(name))
        {
            down--;
        }
        while (up < hurricanes.length && hurricanes[up].getName().equals(name))
        {
            up++;
        }
        down++;
        up--;

        Hurricane[] matches = new Hurricane[up-down+1];
        for (int i = down; i <= up; i++)
        {
            matches[i-down] = hurricanes[i];
        }
        return matches;
    }

    /**
     * Prints the header for the hurricane with their fields under headings
     */
    public void printHeader()
    {
        System.out.println("\n\n");
        System.out.printf("%-4s %-5s %-15s %-5s %-5s %-5s \n", 
            "Year", "Mon.", "Name", "Cat.", "Knots", "Pressure");
    }

    /**
     * Prints the entire hurricanes field.
     */
    public void printHurricanes()
    {
        printHurricanes(hurricanes);
    }

    /**
     * Prints a list of hurricanes given an array of them.
     * @param hurs the array of hurricanes to print
     */
    public void printHurricanes(Hurricane [] hurs)
    {
        if(hurs.length == 0)
        {
            System.out.println("\nVoid of hurricane data.");
            return;
        }
        printHeader();
        for(Hurricane h: hurs)
        {
            System.out.println(h);
        }
    }

    /**
     * Prints the menu for the user to choose which functions to test
     */
    public void printMenu()
    {
        System.out.println("\n\nEnter option: ");
        System.out.println("\t 1 - Print all hurricane data \n" +
            "\t 2 - Print maximum and minimum data \n" +
            "\t 3 - Print averages \n" +
            "\t 4 - Sort hurricanes by year \n" +
            "\t 5 - Sort hurricanes by name \n" +
            "\t 6 - Sort hurricanes by category, descending \n" +
            "\t 7 - Sort hurricanes by pressure, descending \n" +
            "\t 8 - Sort hurricanes by speed \n" + 
            "\t 9 - Search for hurricanes for a given year \n" +
            "\t10 - Search for a given hurricane by name \n" +
            "\t11 - Quit \n");
    }

    /**
     * Prints the maximum and minimum pressure and wind speed.
     */
    public void printMaxAndMin( )
    {
        System.out.println("Maximum wind speed is " + 
            findMaxWindSpeed( ) +
            " knots and minimum wind speed is " + 
            findMinWindSpeed( ) + " knots.");
        System.out.println("Maximum pressure is " + 
            findMaxPressure( ) +
            " and minimum pressure is " + 
            findMinPressure( ) + ".");
    }

    /**
     * Prints the average wind speed, pressure, and category.
     */
    public void printAverages( )
    {
        System.out.printf("Average wind speed is %5.2f knots. \n" , 
            calculateAverageWindSpeed( ));
        System.out.printf("Average pressure is %5.2f. \n" , 
            calculateAveragePressure( ));
        System.out.printf("Average category is %5.2f. \n" , 
            calculateAverageCategory( ));
    }

    /**
     * Method which determines which other methods to call in the class based on
     * user input.
     * @return whether the user is finished with testing
     */
    public boolean interactWithUser( )
    {
        Scanner in = new Scanner(System.in);
        boolean done = false;
        printMenu();
        int choice = in.nextInt();
        // clear the input buffer
        in.nextLine();

        if(choice == 1)
        {
            printHurricanes( ); 
        }
        else if (choice == 2)
        {
            printMaxAndMin( );
        }
        else if (choice == 3)
        {
            printAverages( );
        }
        else if(choice == 4)
        {
            sortYears();
            printHurricanes( );
        }
        else if(choice == 5)
        {
            sortNames();
            printHurricanes( );
        }
        else if(choice == 6)
        {
            sortCategories();
            printHurricanes( );
        }
        else if(choice == 7)
        {
            sortPressures();
            printHurricanes( );
        }
        else if(choice == 8)
        {
            sortWindSpeeds(0, hurricanes.length - 1);
            printHurricanes( );
        }
        else if(choice == 9)
        {
            System.out.print("\n\tWhich year do you want to search for?\n\t");
            int year = in.nextInt();
            printHurricanes(searchYear(year));
        }
        else if(choice == 10)
        {
            System.out.print("\n\tWhich name do you want to search for?\n\t");
            String name = in.next();
            printHurricanes(searchHurricaneName(name));
        }
        else if (choice == 11)
        {
            done = true;
        }  
        return done;
    }

    /**
     * Main method to test the functionality of the HurricaneOrganizerArray class.
     * 
     * @param args  user's information from the command line
     * 
     * @throws IOException  if file with the hurricane information cannot be found
     */
    public static void main (String [] args) throws IOException
    {
        HurricaneOrganizerArray cane = new HurricaneOrganizerArray("hurricanedata.txt");
        boolean areWeDoneYet = false;
        while ( ! areWeDoneYet)
        {
            areWeDoneYet = cane.interactWithUser( );    
        }
    }
}
