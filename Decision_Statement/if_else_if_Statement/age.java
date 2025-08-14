// Write a program to print a age categorise on Child, Teenager and Adult.

package Decision_Statement.if_else_if_Statement;

import java.util.Scanner;
public class age 
{
    public static void main(String[] args) 
    {
        int n;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the you age : ");
        n = sc.nextInt();

        if(n<=12)
        System.out.println("you are Child. ");
        else if(n>13 & n<18)
        System.out.println("you are Teenager. ");
        if(n>=18)
        System.out.println("you are an Adult. ");

        sc.close();
    }   
}

