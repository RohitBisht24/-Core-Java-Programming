// Write a program to check if a number even or odd .

package Decision_Statement.if_else_Statement;
import java.util.Scanner;

public class Even_Odd 
{
    public static void main(String[] args) 
    {
        int n;
        Scanner sc = new Scanner(System.in);

        System.out.print(" Enter  the number : ");
        n = sc.nextInt();

        if(n%2==0)
        System.out.println(" It is a Even Number. ");
        else
        System.out.println("It is a Odd Number. ");

        sc.close();
    }    
}
