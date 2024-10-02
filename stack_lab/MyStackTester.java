public class MyStackTester {
    public static void main(String[] args)
    {
       MyStack<Integer> test = new MyStack<Integer>();

       for (int i = 0; i < 10; i++)
       {
              test.push(i);
       }

       test.pop();
       test.pop();
       test.pop();

       if (test.search(2) != 5)
       {
              System.out.println("failed search 1");
       }
       else
       {
              System.out.println("passed search 1");
       }

       if (test.peek() != 6)
       {
              System.out.println("failed peek");
       }
       else
       {
              System.out.println("passed peek");
       }

       if (test.size() != 7)
       {
              System.out.println("failed size");
       }
       else
       {
              System.out.println("passed size");
       }

       for (int i = 0; i < 6; i++)
       {
              test.pop();
       }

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
