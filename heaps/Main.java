public class Main {
    public static void main(String[] args) {
        Integer[] array = new Integer[12];

        for (int i = 1; i < 12; i++)
        {
            array[i] = (int) (100*Math.random()) + 1;
        }

        HeapDisplay display = new HeapDisplay();
        display.displayHeap(array, 11);

        HeapDisplay display2 = new HeapDisplay();
        HeapUtil util = new HeapUtil();

        util.buildHeap(array);
        display2.displayHeap(array, 11);

    }
}
