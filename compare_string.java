public class compare_string 
{
    public static void main(String[] args) 
    {
        String Name1 = "hello";
        String Name2 = "wello";
        String sentence = ("i am Rohit Bisht");


        if (Name1.compareTo(Name2) == 0)
        {
           System.out.println("Strings are equal"); 
        }else{
            System.out.println("String are not equal" );
        }

        String answer = sentence.substring(11);
        System.out.println(answer);
    }
}