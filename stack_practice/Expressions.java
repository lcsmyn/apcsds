import java.util.Stack;
import java.util.List;
import java.util.Arrays;
import java.util.ArrayList;

/**
 * Write a description of class StringUtil here.
 * 
 * @author Anu Datar
 * @version 10/27/2017
 */

public class Expressions
{
    private static String[] split(String str, String expr)
    {
        int len = str.length();
        ArrayList<String> splits = new ArrayList<String>();
        int splitIndex = 0;
        for (int i = 0; i < len; i++)
        {
            if (str.substring(i, i+1).equals(expr))
            {
                if (i != splitIndex)
                {
                    splits.add(str.substring(splitIndex, i));
                }
                splitIndex = i+1;
            }
        }
        splits.add(str.substring(splitIndex, len));
        String[] returnValue = new String[splits.size()];
        returnValue = splits.toArray(returnValue);
        return returnValue;
    }

    // parenthesis matching : An expression is said to be balanced if
    // every opener has a corresponding closer, in the right order
    // {, [ or ( are the only types of brackets allowed
    // @param   expression containing operands operators 
    //          and any of the 3 supportedbrackets
    // @return  true is the parenthesis are balanced         
    //          false otherwise
    public static boolean matchParenthesis(String expression)
    {
        int len = expression.length();
        Stack<String> parentheses = new Stack<String>();

        for (int i = 0; i < len; i++)
        {
            String character = expression.substring(i, i+1);
            
            if (parentheses.isEmpty())
            {
                if (character.equals("(") || character.equals("[") || character.equals("{"))
                {
                    parentheses.push(character);
                }
                if (character.equals(")") || character.equals("]") || character.equals("}"))
                {
                    return false;
                }
            }
            else
            {
                String compare = parentheses.peek();

                if (character.equals(")"))
                {
                    if (compare.equals("("))
                    {
                        parentheses.pop();
                    }
                    else
                    {
                        return false;
                    }
                }
                if (character.equals("]"))
                {
                    if (compare.equals("["))
                    {
                        parentheses.pop();
                    }
                    else
                    {
                        return false;
                    }
                }
                if (character.equals("}"))
                {
                    if (compare.equals("{"))
                    {
                        parentheses.pop();
                    }
                    else
                    {
                        return false;
                    }
                }
                if (character.equals("(") || character.equals("[") || character.equals("{"))
                {
                    parentheses.push(character);
                }
            }
        }
        return (parentheses.isEmpty());
    }
    // returns a string in postfix form 
    // if given an expression in infix form as a parameter
    // does this conversion using a Stack
    // @param expr valid expression in infix form
    // @return equivalent expression in postfix form
    public static String infixToPostfix(String expr)
    {
        Stack<String> postFix = new Stack<String>();
        String strPostfix = "";
        String[] tokens = split(expr, " ");
        int len = tokens.length;
        String[] operations = {"+", "-", "*", "/", "%"};
        List operationsList = Arrays.asList(operations);
        String[] open = {"(", "[", "{"};
        List openList = Arrays.asList(open);
        String[] close = {")", "]", "}"};
        List closeList = Arrays.asList(close);
        
        for (int i = 0; i < len; i++)
        {
            String item = tokens[i];
            int prec = getPrec(item);

            if (operationsList.contains(item))
            {
                while (!postFix.isEmpty() && getPrec(postFix.peek()) >= prec)
                {
                    strPostfix += (postFix.pop() + " ");
                }
                postFix.push(item);
            }
            else if (openList.contains(item))
            {
                postFix.push(item);
            }
            else if (closeList.contains(item))
            {
                String openParen = open[closeList.indexOf(item)];
                while (!postFix.peek().equals(openParen))
                {
                    strPostfix += (postFix.pop() + " ");
                }
                postFix.pop();
            }
            else
            {
                strPostfix += (item + " ");
            }
        }

        while (!postFix.isEmpty())
        {
            strPostfix += (postFix.pop() + " ");
        }
        // Write code here
        return strPostfix;
    }

    private static int getPrec(String str)
    {
        if (str.equals("+") || str.equals("-"))
        {
            return 1;
        }
        if (str.equals("*") || str.equals("/") || str.equals("%")) {
            return 2;
        }
        else
        {
            return -1;
        }
    }

    // returns the value of an expression in postfix form
    // does this computation using a Stack
    // @param expr valid expression in postfix form
    // @return value of the expression
    // @precondition postfix expression  
    //               contains numbers and operators + - * / and %
    //               and that operands and operators are separated by spaces
    public static double evalPostfix(String expr)
    {
        Stack<Integer> postfixOperands = new Stack<Integer>();
        String[] tokens = expr.split(" ");
        int len = tokens.length;
        String[] operations = {"+", "-", "*", "/", "%"};
        List operationsList = Arrays.asList(operations);

        for (int i = 0; i < len; i++)
        {
            String item = tokens[i];
            if (operationsList.contains(item))
            {
                int op1 = postfixOperands.pop();
                int op2 = postfixOperands.pop();

                if (item.equals("+"))
                {
                    postfixOperands.push(op2 + op1);
                }
                if (item.equals("-"))
                {
                    postfixOperands.push(op2 - op1);
                }
                if (item.equals("*"))
                {
                    postfixOperands.push(op2 * op1);
                }
                if (item.equals("/"))
                {
                    postfixOperands.push(op2 / op1);
                }
                if (item.equals("%"))
                {
                    postfixOperands.push(op2 % op1);
                }
            }
            else
            {
                postfixOperands.push(Integer.valueOf(item));
            }
        }

        return postfixOperands.peek();
    }

    // Tester to check if infix to postfix and evaluate postfix work well
    public static void main(String[] args)
    {
        String exp = "2 + 3 * 4";
        test(exp, 14);

        exp = "8 * 12 / 2";
        test(exp, 48);

        exp = "5 % 2 + 3 * 2 - 4 / 2";
        test(exp, 5);   

        exp = "( 2 + 3 ) * 4";
        test(exp, 20);

        exp = "( { 1 + 2 } * 3 + 2 ) * 4 + [ 3 - 1 ]";
        test(exp, 46);

        // test balanced expressions
        testBalanced("{ 2 + 3 } * ( 4 + 3 )", true);
        testBalanced("} 4 + 4 { * ( 4 + 3 )", false);
        testBalanced("[ [ [ ] ]", false);
        testBalanced("{ ( } )", false);
        testBalanced("( ( ( ) ) )", true);
    }

    public static void test(String expr, double expect)
    {
        String post = infixToPostfix(expr);        
        double val = evalPostfix(post);

        System.out.println("Infix: " + expr);
        System.out.println("Postfix: " + post);
        System.out.println("Value: " + val);
        if (val == expect)
        {
            System.out.print("** Success! Great Job **");
        }
        else
        {
            System.out.print("** Oops! Something went wrong. ");
            System.out.println("Check your postfix and eval methods **");
        }
    }

    public static void testBalanced(String ex, boolean expected)
    {
        boolean act = matchParenthesis(ex);
        if (act == expected)
            System.out.println("** Success!: matchParenthesis(" + ex + ") returned " + act);
        else
        {
            System.out.print("** Oops! Something went wrong check : matchParen(" + ex + ")");
            System.out.println(" returned " + act + " but should have returned " + expected);
        }
    }
}
