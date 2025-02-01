/**
* Write a complete class description of  Sorter  here.
*/
public class Sorter
{
    private SortDisplay display;
    
    /**
    * main method instantiates a sorter instance
    * Usage: called directly by the IDE or when Java is launched 
    * ------------------------------------------
    * Creates a Sorter object, but calls no methods from Sorter 
    * because the GUI SortDisplay calls sort methods in Sorter
    * 
    * @params args an array of arguments for legacy command line
    *              the values are not used
    */
    public static void main(String[] args)
    {
        Sorter sorter = new Sorter();
        // Integer[] test = {1, 4, 2, 3};
        // sorter.merge(test, 0, (test.length-1)/2, test.length-1);
        // for (int i = 0; i < test.length; i++)
        // {
        //     System.out.print(test[i] + " ");
        // }
    }
    
    /**
    * Constructor: Sorter()
    * Useage:  Sorter aSorter = new Sorter()
    * ________________________________________
    * constructor for Sorter objects.  Creates a new display, which controls
    * all of the sorting by means of call-backs to this class.
    */
    public Sorter()
    {
        display = new SortDisplay(this);
    }

    /**
     * Method: indexOfMin()
     * Usage: 
     */
    public int indexOfMin(Comparable[] a, int startIndex)
    {
        if (startIndex >= a.length)
        {
            return -1;
        }
        else
        {
            Comparable min = a[startIndex];
            int minIndex = startIndex;
            for (int i = startIndex+1; i < a.length; i++)
            {
                if (a[i].compareTo(min) < 0)
                {
                    min = a[i];
                    minIndex = i;
                }
            }
            return minIndex;
        }
    }

    /**
     * Method: selectionSort()
     * Usage: 
     */
    public void selectionSort(Comparable[] a)
    {
        for (int i = 0; i < a.length; i++)
        {
            int minIndex = indexOfMin(a, i);
            Comparable temp = a[minIndex];
            a[minIndex] = a[i];
            display.update();
            a[i] = temp;
            display.update();
        }
    }

    /**
     * Method: insert()
     * Usage: 
     */
    public void insert(Comparable[] a, int nextIndex)
    {
        int currIndex = nextIndex;
        while (currIndex > 0)
        {
            Comparable swapVal = a[currIndex-1];
            Comparable val = a[currIndex];
            if (swapVal.compareTo(val) > 0)
            {
                a[currIndex] = swapVal;
                a[currIndex-1] = val;
                currIndex--;
            }
            else
            {
                currIndex = 0;
            }
        }
    }

    /**
     * Method: insertionSort()
     * Usage: s
     */
    public void insertionSort(Comparable[] a)
    {
        for (int i = 1; i < a.length; i++)
        {
            insert(a, i);
            display.update();
        }
    }

    /**
     * Method: mergesort()
     * Usage: 
     */
    public void mergesort(Comparable[] a)
    {
        mergesortHelp(a, 0, a.length-1);
        display.update();
    }

    /**
     * Method: mergesortHelp()
     * Usage: 
     */
    private void mergesortHelp(Comparable[] a, int lowIndex, int highIndex)
    {
        if (lowIndex != highIndex)
        {
            int midIndex = (lowIndex + highIndex)/2;
            mergesortHelp(a, lowIndex, midIndex);
            mergesortHelp(a, midIndex+1, highIndex);
            merge(a, lowIndex, midIndex, highIndex);
        }   
        display.update();
    }
    
    /**
    * method merge()
    * Useage: merge(inputArray, lowIndex, midIndex, highIndex)
    *_______________________________________________
    * Merges the two halves of the input array into one.  The method assumes
    * that each half of the input array is sorted as follows:
    * 
    *                a[lowIndex] to a[midIndex] are in increasing order.
    *                a[midIndex + 1] to a[highIndex] are in increasing order.
    * The method creates an array to hold the output.  It then establishes 
    * two pointers into the two halves of the input array.  The values at the
    * pointer locations are compared, and the smallest is added to the output
    * array.  The corresponding pointer is then increased by one.  In the event
    * either half becomes empty, the remaining values are copied to the output
    * array.
    * Postcondition: a[lowIndex] to a[highIndex] are in increasing order.
    *
    * @param a is the input array of Comparable values
    * @param lowIndex is the index into the array a corresponding to the beginning
    *        of the first half of the array to merge
    * @param midIndex is the index of the last value in the first half of the array
    * @param highIndex is the index of the last value in the second half of the array
    */
    private void merge(Comparable[] a, int lowIndex, int midIndex, int highIndex)
    {
        Comparable[] newArr = new Comparable[highIndex-lowIndex+1];
        int p1 = lowIndex;
        int p2 = midIndex+1;
        int point = 0;
        
        while (p1 <= midIndex && p2 <= highIndex)
        {
            Comparable val1 = a[p1];
            Comparable val2 = a[p2];
            if (val1.compareTo(val2) < 0)
            {
                newArr[point] = val1;
                p1++;
            }
            else
            {
                newArr[point] = val2;
                p2++;
            }
            point++;
        }
        
        // Comparable finalVal1 = a[p1];
        // Comparable finalVal2 = a[p2];
        // if (finalVal1.compareTo(finalVal2) < 0)
        // {
        //     newArr[point] = finalVal1;
        //     newArr[point+1] = finalVal2;
        // }
        // else
        // {
        //     newArr[point] = finalVal2;
        //     newArr[point+1] = finalVal1;
        // }
        for (int i = p1; i <= midIndex; i++)
        {
            newArr[point] = a[i];
            point++;
        }
        for (int i = p2; i <= highIndex; i++)
        {
            newArr[point] = a[i];
            point++;
        }


        for (int i = lowIndex; i <= highIndex; i++)
        {
            a[i] = newArr[i-lowIndex];
        }
    }
}