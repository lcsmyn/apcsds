import java.util.Arrays;
/**
 * The Main class tests the methods used in HeapUtil.
 * @author Lucas Yuan
 * @version December 10th
 */
public class Main {
    public static void main(String[] args) {
        // defines first array
        Comparable[] array = new Comparable[12];

        // inserts random integers from 1 to 100 into the array
        for (int i = 1; i < 12; i++)
        {
            array[i] = (int) (100*Math.random()) + 1;
        }

        // constructs heap displays
        HeapDisplay display = new HeapDisplay();
        HeapDisplay display2 = new HeapDisplay();
        HeapDisplay display3 = new HeapDisplay();
        HeapDisplay display4 = new HeapDisplay();
        HeapDisplay  display5 = new HeapDisplay();

        // constructs a HeapUtil object for array
        HeapUtil util = new HeapUtil(11);

        // tests buildHeap
        util.buildHeap(array);
        display.displayHeap(array, 11);
        // tests insert
        array = util.insert(array, 70);
        display2.displayHeap(array, 12);
        // tests remove
        util.remove(array);
        display3.displayHeap(array, 11);

        // makes new array for heapsort
        Comparable[] arr = new Comparable[11];
        // adds in random elements
        for (int i = 1; i < 11; i++)
        {
            arr[i] = (int) (100*Math.random()) + 1;
        }
        // array before sorting
        System.out.println(Arrays.toString(arr));
        display4.displayHeap(arr, 10);
        // sorts the array
        arr = util.heapSort(arr);
        // array after sorting
        System.out.println(Arrays.toString(arr));
        display5.displayHeap(arr, 10);


    }
}
