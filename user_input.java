// Write a Program to Addition tow number in user define values .

import java.util.Scanner;
public class user_input
{
    public static void main(String[] args)
    {
        int a, b, c;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the first number : ");
        a = sc.nextInt();
        System.out.print("Enter the Second number : ");
        b = sc.nextInt();

        c = a + b ;

        System.out.println("Additon sum is : " +c );

        sc.close();


    }
}