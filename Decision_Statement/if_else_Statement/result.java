// Write a Program to check if a student pass and failed.   

package Decision_Statement.if_else_Statement;

import java.util.Scanner;
class result 
{
    public static void main(String[] args) 
    {
        int n;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Marks : ");
        n = sc.nextInt();

        if (n>30)
        System.out.println("Pass");
        else
        System.out.println("Fail");

        sc.close();
    }
}