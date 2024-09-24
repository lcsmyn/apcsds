import java.util.*;

public class MyArrayListExtraTester {
        //determines whether it prints each operation
    private static final boolean DEBUG = true;

    public static void main(String[] args)
    {
        System.out.println("Test removing all elements :");
        MyArrayList<Integer> your = new MyArrayList<Integer>();
        for (int i=10; i<100; i+=10)
        {
            your.add(i);
        }
        if (your.size() != 9)
            {
                debug("Whoops ... something's wrong");
                throw new RuntimeException("... ");
           }        
        Iterator<Integer> your_it = your.iterator();
        while (your_it.hasNext())
        {
            your_it.next();
            your_it.remove();
        }
        if (your.size() != 0)
            {
                debug("Whoops ... something's wrong");
                throw new RuntimeException("... ");
           }  

        //////
        // System.out.println("Test Iterator's next Exception :");
        // your = new MyArrayList<Integer>();
        // for (int i=10; i<100; i+=10)
        // {
        //     your.add(i);
        // }
        // your_it = your.iterator();
        // if (your_it.hasNext())
        // {
        //     your.add(101);
        //     your_it.next(); // should throw exception
        // }


        // System.out.println("Test ListIterator :");
        // your = new MyArrayList<Integer>();
        // ArrayList<Integer> real = new ArrayList<Integer>();
    
        // for (int i=10; i<100; i+=10)
        // {
        //     your.add(i);
        //     real.add(i);
        // }
        
        // debug("your:  " + your);
        // debug("real:  " + real);
        
        // your_it = your.listIterator();
        // Integer yourVal;
        // Integer value;
        // int index=0;
        // while (your_it.hasNext())
        // {
        //     yourVal = your_it.next();
        //     value = realit.get(index);
        //     if (!(yourVal == value))
        //     {
        //         debug("Whoops ... something's wrong");
        //         throw new RuntimeException("it.next( ) returned " +
        //              yourVal + " and should return " + value);
        //    }
        //  debug("it.next() returned " +
        //              yourVal + " and matches get(" + index +") which returned " + value);
        //     if (your_it.nextIndex() != index ){
        //         debug("Whoops ... something's wrong");
        //         throw new RuntimeException("....");
        //     }
        //  index++;   
        // }
        
        // while (your_it.hasPrevious())
        // {
        //     yourVal = your_it.previous();
        //     value = realit.get(index);
        //     if (!(yourVal == value))
        //     {
        //         debug("Whoops ... something's wrong");
        //         throw new RuntimeException("it.next( ) returned " +
        //              yourVal + " and should return " + value);
        //    }
        //  debug("it.next() returned " +
        //              yourVal + " and matches get(" + index +") which returned " + value);
        //     if (your_it.previousIndex() != index ){
        //         debug("Whoops ... something's wrong");
        //         throw new RuntimeException("....");
        //     }
        //  index--;   
        // }
                
        // your_it = your.iterator();
        // while (your_it.hasNext())
        // {
        //     yourVal = your_it.next();
        //     if (yourVal == 20)
        //     {
        //         debug("Calling remove() removed  " + yourVal);
        //         your_it.remove();                               
        //     }
        // }        

        debug("your:  " + your);
        //debug("real:  " + realit);
        
        System.out.println("Now you truly win!!!");
    }


    private static void debug(String s)
    {
        if (DEBUG)
            System.out.println(s);
    }

    private static int random(int n)
    {
        return (int)(Math.random() * n);
    }
}
