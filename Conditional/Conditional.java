import java.util.*;
public class Conditional {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Insert the Value of a= ");
        int a=sc.nextInt();
        System.out.print("Insert the Value of b= ");
        int b=sc.nextInt(); 
        System.out.print("Insert the Value of c= "); 
        int c=sc.nextInt();

        if(a>b && a>c)
        {
            System.out.println("the gretest no is a= " +a);
        }
        else if(b>c)
        {
            System.out.println("The gretest no is b= "+b);
        }
        else{
            System.out.println("The gretest no is c= "+c);
        }
     sc.close();   
    }
}

