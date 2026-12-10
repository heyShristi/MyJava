import java.util.*;
public class EvenOdd {
    public static void main (String args[])
    {
         Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Number! ");
        int a=sc.nextInt();

        if(a%2==0)
        {
            System.out.println("The no is even!");
        }
        else
        {
            System.out.println("The no is Odd!");
        }
        sc.close();
    }
}