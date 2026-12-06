import java.util.*;
class Reamainder
{
      public static void main(String args[])
      {
             Scanner sc=new Scanner(System.in);
             int a,b,c;
          System.out.println("Enter Two Numbers");
             a=sc.nextInt();
             b=sc.nextInt();
             c=a%b;
          System.out.println("The remainder is= "+c);
          sc.close();
       }
}