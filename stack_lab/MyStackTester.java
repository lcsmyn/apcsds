public class MyStackTester {
    public static void main(String[] args)
    {
       // initializes testing stack
       MyStack<Integer> test = new MyStack<Integer>();

       // pushes values onto stack
       for (int i = 0; i < 10; i++)
       {
              test.push(i);
       }

       // tests pop
       test.pop();
       test.pop();
       test.pop();

       // tests search the first time
       if (test.search(2) != 5)
       {
              System.out.println("failed search 1");
       }
       else
       {
              System.out.println("passed search 1");
       }

       // tests peek
       if (test.peek() != 6)
       {
              System.out.println("failed peek");
       }
       else
       {
              System.out.println("passed peek");
       }

       // tests size
       if (test.size() != 7)
       {
              System.out.println("failed size");
       }
       else
       {
              System.out.println("passed size");
       }

       // pops remaining values from stack
       for (int i = 0; i < 6; i++)
       {
              test.pop();
       }

       // tests search to see if it returns -1
       if (test.search(1) != -1)
       {
              System.out.println("failed search 2");
       }
       else
       {
              System.out.println("passed search 2");
       }


    }
}
