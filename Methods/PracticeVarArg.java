public class PracticeVarArg
{
    /*MAXIMUM */
    static int max(int...A)
    {
        if (A.length==0) return Integer.MIN_VALUE;
        int m=A[0];
        for(int i=0; i<A.length; i++)
        {
            if(A[i]>m)
                m=A[i];
        }
        return m;
    }
    /*SUM */
    static int sum(int...x)
    {
        int sum=0;
        for(int i=0; i<x.length; i++)
        {
            sum+=x[i];
        }
        return sum;
    }
    /*DISCOUNT */
    static double discount(double... P)
    {
        double sum=0;

        for(int i=0; i<P.length; i++)
            sum+=P[i];

        if(sum<=500)
            return sum=sum-(sum*0.10);
        else if(sum<=1000)
           return sum=sum-(sum*0.30);
        else 
           return sum=sum-(sum*0.50);
    }
    
public static void main(String[] args)
{
    double[] A={2,6,8,4,9,2,12,12,6,13};
    // System.out.print(discount()+", ");
    // System.out.print(discount(.98)+", ");
    System.out.print(discount(91,8,5556.7,9857.9)+);
    //System.out.print(discount(A));

}
}
