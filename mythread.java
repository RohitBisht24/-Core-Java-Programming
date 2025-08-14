public class mythread extends Thread
{
    public void run()
    {
            System.out.println("I am a Thread class.    ");
    }
    public static void main(String[] args) 
    {
        mythread put = new mythread();
        put.start();   
    }
}