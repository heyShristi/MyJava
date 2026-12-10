public class MaxArray 
{
    static int max(int A[])
    {
        int max1, max2;
        max1=max2=A[0];
        for(int i=0; i<A.length; i++)
        {
            if(A[i]>max1)
                max2=max1;
            
                max1=A[i];
        }
        return max1;
    }    
public static void main(String[] args)
{
    int[] A={9, 5, 12, 13, 7, 11, 11, 32};
    System.out.println(max(A));    
}
}
