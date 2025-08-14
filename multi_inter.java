interface A
{
    void func1();
}
interface B
{
    void func2();
}
 class C implements A, B
{
    void display()
    {
        System.out.println("i am a Devired class");
    }
    public void func1()
    {
        System.out.println(" I am a Base class1");
    }

    public void func2()
    {
        System.out.println("I am a Base class2");
    }
}
public class multi_inter 
{
    public static void main(String[] args) 
    {
        C put = new C();
        put.func1();
        put.func2();
        put.display();
    }
}
