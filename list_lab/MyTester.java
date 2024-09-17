import java.util.*;

public class MyTester {
    public static void main(String[] args)
    {
        MyArrayList<Integer> your = new MyArrayList<Integer>();
        ArrayList<Integer> real = new ArrayList<Integer>();

        your.add(12);
        your.add(13);
        your.add(14);
        your.add(15);
        your.add(2, 9);
    }
}
