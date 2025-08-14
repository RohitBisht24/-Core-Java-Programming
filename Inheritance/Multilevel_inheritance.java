package Inheritance;


public class Multilevel_inheritance 
{
    void func1()
    {
        System.out.println("Base class");
    }    
}
class abc extends Multilevel_inheritance
{
    void func2()
    {
        System.out.println("Derived Class");
    }
}
class def extends abc 
{
    void func3()
    {
        System.out.println("Derived Class2");
    }
    public static void main(String[] args) 
    {
        def put = new def();
        put.func1();
        put.func2();
        put.func3();    
    }
}
