import java.util.Stack;

/**
 * Write a description of class StringUtil here.
 * 
 * @author Anu Datar
 * @version 10/27/2017
 */
public class StringUtil
{
    //reverse a string using a Stack and substring not charAt
    public static String reverseString(String str)
    {
        Stack<String> reverser = new Stack<String>();
        int len = str.length();
        for (int i = 0; i < len; i++)
        {
            reverser.push(str.substring(i, i+1));
        }

        String returnValue = "";
        for (int i = 0; i < len; i++)
        {
            returnValue += reverser.pop();
        }

        return returnValue;
    }

    // must use reverse written above
    public static boolean isPalindrome(String s)
    {
        return (s.equals(reverseString(s)));
    }

    // The tester for checking that reverse and isPalindrome work well.
    public static void main(String[] args)
    {
        String test =  "racecar";
        String test2 = "notapalindrome";

        if ( !("".equalsIgnoreCase(reverseString(""))) )
            System.out.println("An empty string is palindrome");

        if ( !("a".equalsIgnoreCase(reverseString("a"))) )
            System.out.println("\"a\" is a palindrome");

        if ( !("aa".equalsIgnoreCase(reverseString("aa"))) )
            System.out.println("Error: \"aa\" is a palindrome");

        if (!test.equalsIgnoreCase(reverseString(test)))
            System.out.println("Error: " + test + " is a palindrome");
        else
            System.out.println("Success " + test + " matched " + reverseString(test));

        if (test2.equalsIgnoreCase(reverseString(test2)))
            System.out.println("Error: " + test2 + " is a palindrome");


    }
}
