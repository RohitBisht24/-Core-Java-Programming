

import java.util.Scanner;

public class pac1  
{
    public void display()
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