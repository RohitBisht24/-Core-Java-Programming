import java.util.*;

public class Strings
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the your First Name : ");
        String first = sc.nextLine(); 

        System.out.print("Enter the your Last Name : ");
        String last = sc.nextLine(); 

        System.out.println("Hello "+first+ " " +last+" Welcome to Strings. ") ;  
        
        // define length of string.
        String size = first + last ;
        System.out.println("The number of string is : " +   size.length());

        // charAT
        for (int i = 0; i <size.length(); i++) 
        {
            System.out.println(size.charAt(i));   
        }

        // Upper case of String.
        System.out.println(size.toUpperCase());

         // Lower case of String.
        System.out.println(size.toLowerCase());
        
        sc.close();
    } 
}
