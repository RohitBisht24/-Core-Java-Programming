public class constructor 
{
    void display()  //default Constructor 
    {
        System.out.println("It is a default Constructor ");
    }
    void disp(int a)  //Parameterized Constructor
    {
        System.out.println("It is a Parameterized Constructor ");
    }
    public static void main(String[] args) 
    {
        constructor put = new constructor();
        put.display();
        put.disp(20);
    }
}

