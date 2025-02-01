/**
 * The Searching class implements methods to search an array for an element
 * @author Lucas Yuan
 * @version January 30th, 2025
 */
public class Searching {
    private int[] arr;

    /**
     * @param myArr the array to search
     */
    public Searching(int[] myArr)
    {
        arr = myArr;
    }

    /**
     * @param myArr the array to search
     */
    public void setArr(int[] myArr)
    {
        arr = myArr;
    }

    /**
     * @param target the target value
     * @return index of the target value, -1 if not in array
     * Best Case: O(1)
     * Worst Case: O(n)
     */
    public int linearSearch(int target)
    {
        for (int i = 0; i < arr.length; i++)
        {
            if (target == arr[i])
            {
                return i;
            }
        }
        return -1;
    }

    /**
     * @param target the target value
     * @return index of the target value, -1 if not in array
     * Best Case: O(1)
     * Worst Case: O(log n)
     */
    public int binarySearch(int target)
    {
        int low = 0;
        int high = arr.length - 1;
        int mid = (low + high)/2;
        while (low <= high)
        {
            int val = arr[mid];
            if (val > target)
            {
                high = mid - 1;
            }
            else if (val < target)
            {
                low = mid + 1;
            }
            else
            {
                return mid;
            }
            mid = (low + high)/2;
        }
        return -1;
    }
}