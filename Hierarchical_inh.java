//package Inheritance;

public class Hierarchical_inh
{
    void display()
    {
        System.out.println("Base class");
    }
}
class abc extends Hierarchical_inh
{
    void disp()
    {
        System.out.println("Derived Class");
    }
}
class def extends Hierarchical_inh
{
    void func1()
    {
        System.out.println("Derived Class");
    }
// }
// class Answer 
// {
    public static void main(String[] args) 
    {
        abc put1 = new abc();
        put1.display();
        put1.disp();

        def put2 = new def();
        put2.display();
        put2.func1();
    }
}

