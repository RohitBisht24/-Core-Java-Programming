abstract class Abstract_class
{
    abstract void display();
    void disp()
    {
        System.out.println("nom-abstract function");
    }
}
class def extends Abstract_class 
{
    void display()
    {
        System.out.println("Derived class");
    }
    public static void main(String[] args) 
    {
        def d = new def();
        d.disp();
        d.display();   
    }
}

