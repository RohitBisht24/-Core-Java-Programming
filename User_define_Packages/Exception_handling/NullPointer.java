package Exception_handling;

public class NullPointer 
{
    public static void main(String[] args) 
    {
        String str ="rohit";
        try{
        System.out.println(str.toUpperCase());
        }
        catch(NullPointerException a)
        {
            System.out.println(a);
            System.out.println("null can't be casted");
        }
    }
}
