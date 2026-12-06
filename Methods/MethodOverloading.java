public class MethodOverloading
{
    /*OVERLOADING EXAMPLE: */
    static int max(int x, int y)
    {
        return x>y? y:x;
    }
    static float max(float x, float y)
    {
        return x>y? x:y;
    }
    static int max(int x, int y, int z)
    {
        if(x>y && x>z)
            return x;
        else if(y>z && y>x)
            return y;
        else 
            return z;
    }

    /*AREA: */
    static double area(double l, double b)
    {
        double ar=l*b;
        return ar;
    }
    static double area(double r)
    {
        double ar=Math.PI*r*r;
        return ar;
    }

    /*REVERSE */
    static int rev(int n)
    {
        int rev=0;
     do{
        int r=n%10;
        rev=rev*10+r;
        n/=10;
        }while(n!=0);
        return rev;
    }
    static int[] rev(int[] A)
    {
        int B[]=new int[A.length];
        for(int i=A.length-1, j=0; i>=0; i--, j++)
            B[j]=A[i];
          return B;
    }

    /* VALIDATE */
    static boolean valid(String name)
    {
        return name.matches("[A-Za-z//S]*");
    }
    static boolean valid(int age)
    {
        return age>=3 && age<=16;
    }

public static void main(String[] args)
{
    int[] A={2,6,8,9,7,8,3};
    int B[]=rev(A);
    //for(int x:B){
    //System.out.print(rev(x)+" ");
    //}

    System.out.println(valid("SHrti"));
    System.out.println(valid(22));

}
}
