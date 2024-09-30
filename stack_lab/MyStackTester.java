package stack_lab;

public class MyStackTester {
    public static void main(String[] args)
    {
        MyStack<Integer> vihaan = new MyStack<Integer>();
        vihaan.push(1);
        vihaan.push(2);
        vihaan.push(12);
        vihaan.push(90);
        System.out.println(vihaan.peek());
        vihaan.pop();
        System.out.println(vihaan.search(2));
    }
}
