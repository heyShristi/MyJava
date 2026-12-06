public class Array
{
    public static void main(String[] args) 
    {

      // 1D Array 

     int A[]=new  int[10];
     int B[]={1,2,3,4,5,6};
     int C[];
     C=new int[10];
     B[4]=15;

     for(int i=0; i<B.length; i++)
     {
        System.out.print(B[i]++);  //Values of B[] will be printed as well as post incremented.
     }
         System.out.println("");

     for(int x:B)  // This time the incremented values will be printed.
     {
        System.out.print(x+" ");
     }
    }
}