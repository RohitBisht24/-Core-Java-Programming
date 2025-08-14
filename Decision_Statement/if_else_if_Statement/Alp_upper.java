// Write a program to fint if a character entered by user if upper case or not.

package Decision_Statement.if_else_if_Statement;

import java.util.Scanner;
public class Alp_upper 
{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a character :");
        char ch = scanner.next().charAt(0);
        
        if (Character.isUpperCase(ch)) {
            System.out.println(ch + " is an uppercase character.");
        } else {
            System.out.println(ch + " is not an uppercase character.");
        }
        
        scanner.close();
    }
    
        
}
