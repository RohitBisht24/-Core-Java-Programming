package Inheritance;

public class Single_inheritance
{
    void func1()
    {
        System.out.println("Base class");
    }  
}
class abc extends Single_inheritance
{
    void func2()
    {
        System.out.println("Derived Class");
    }
    public static void main(String[] args) 
    {
        abc put = new abc();
        put.func1();
        put.func2();     
    }
}
