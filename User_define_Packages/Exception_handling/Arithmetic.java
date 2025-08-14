package Exception_handling;

public class Arithmetic
{
    public static void main(String[] args)
    {
        int a=10, b=0, c;
        try
        {
        c = a/b;
        System.out.print("value c is : " +c);
        }
        catch(ArithmeticException ae)
        {
            System.out.println(ae);
            System.out.println("value connat divide by zero");
        }
    }

}