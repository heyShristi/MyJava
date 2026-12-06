import java.util.Scanner;
public class GCD
{
    static int HCF(int x, int y)
    {
        do
    {
        if(x>y)
            x-=y;
        else if(y>x)
            y-=x;
    }while(x!=y);
        return x;
    }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Two Numbers: ");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=HCF(a, b);
        System.out.println("GCD is: "+c);
    }    
}
