abstract class Abstract_class2 
{
    abstract void display();  
}
abstract class def extends Abstract_class2
{
    abstract void display();
}
class ghi extends def 
{
    void display()
    {
        System.out.println("Hello");
    }
    public static void main(String[] args) 
    {
        ghi d = new ghi();
        d.display();    
    }
}