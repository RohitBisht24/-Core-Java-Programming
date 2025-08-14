import java.util.Scanner;

class palindrome {
    public static void main(String[] args) {
        int n, c, s=0, r ;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter any number : ");
        n = sc.nextInt();

        c = n;

        while (n > 0) 
        {
            r = n % 10;
            s = (s * 10) + r;
            n = n / 10;
        }

        if (c == s)
            System.out.println("Palindrome Number.");
        else
            System.out.println("Not a Palindrome number.");

        sc.close();
    }
}
