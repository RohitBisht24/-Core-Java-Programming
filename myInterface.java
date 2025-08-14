interface A
{
    default void func1()
    {
        System.out.println("Default function.");
    }
    static void func2()
    {
        System.out.println("Static function");
    }
}
class myiterface implements A
{
    public static void main(String[] args)
    {
        myiterface put = new myiterface();
        put.func1();
        A.func2();    
    }
} 