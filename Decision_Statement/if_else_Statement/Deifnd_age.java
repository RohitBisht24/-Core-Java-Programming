// Write a program to print a age to check is you are an adult and not .

package Decision_Statement.if_else_Statement;

import java.util.Scanner;
public class Deifnd_age 
{
    public static void main(String[] args)
    {
        int age ;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age : ");
        age = sc.nextInt();

        if(age>=18)
        System.out.println("You are an Adult.");
        else
        System.out.println("Yor are not a Adult ");

        sc.close();
    }
}
