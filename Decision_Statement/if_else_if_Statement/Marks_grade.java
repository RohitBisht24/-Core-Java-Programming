// Write a Program to classify a student's grades based of their marks.

package Decision_Statement.if_else_if_Statement;

import java.util.Scanner;
public class Marks_grade 
{
    public static void main(String[] args) 
    {
        int n;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your marks : ");
        n = sc.nextInt();

        if(n<30)
        System.out.println("C grade. ");
        else if(n<=60)
        System.out.println("B grade. ");
        else if(n<=80)
        System.out.println("A grade. ");
        else
        System.out.println("A+ grade. ");

        sc.close();
    }   
}
