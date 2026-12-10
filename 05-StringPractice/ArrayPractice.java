import java.util.Scanner;
public class ArrayPractice {
    public static void main(String [] args)
    {
        Scanner sc= new Scanner(System.in);

        // FINDING SUM OF ALL ELEMENTS 
        
        // int A[]={3,9,7,8,12,6,15,5,4,10};
        // int sum=0;

        // for(int i=0; i<A.length; i++)
        // {
        //     sum+=A[i];
        // }
        // System.out.println("Sum: " + sum);
               //OR
        // for(int x:A)
        // {
        //     sum+=x;
        // }
        // System.out.println("Sum is: " + sum);


        // SEARCHING AN ELEMENT


        // System.out.println("Enter the Key: ");
        // int key=sc.nextInt();

        // for(int i=0; i<A.length; i++)
        // {
        //     if (A[i]==key)
        //     {
        //         System.out.println(i);
        //         System.exit(0); // To exit the programme.
        //     }
        // } System.out.println("Element Not Found!");


        //  FINDING MAXIMUM ELEMENT


        // int max=A[0];
        // int max2=max;

        // for(int i=0; i < A.length; i++)
        // {
        //     if (A[i] > max)
        //     {
        //         max2=max;
        //         max=A[i];
        //     }
        // } 
        // System.out.println("Max2 is: " + max2);


        // LEFT ROTATING OF ARRAY

        int A[]={5,9,6,10,12,7,3,5,4,2};
        
    //    for(int x:A)
    //    {
    //     System.out.print(x+", ");
    //    }
    //    System.out.println("");

    //    int temp=A[0];
    //    for(int i=1; i<A.length; i++)
    //    {
    //     A[i-1]=A[i];
    //    }
    //     A[A.length - 1]=temp;
    //     for(int x:A)
    //    {
    //     System.out.print(x+", ");
    //    }

        //RIGHT ROTATION

        
   //     for(int x:A)
   //     {
   //      System.out.print(x+", ");
   //     }
   //     System.out.println("");

   //     int temp=A[A.length - 1];
   //  for(int i=0; i<A.length-1; i++)
   //     {
   //      A[i]=A[i+1];
   //     }
   //      A[0]=temp;
       
   //  for(int x:A)
   //     {
   //      System.out.print(x+", ");
   //     }
       

       //RIGHT ROTATION


   //     for(int x:A)
   //     {
   //      System.out.print(x+", ");
   //     }
   //     System.out.println("");

   //     int temp=A[A.length - 1];

   //  for(int i=A.length-1; i>=1; i--)
   //     {
   //      A[i]=A[i-1];
   //     }
   //      A[0]=temp;
   //  for(int x:A)
   //     {
   //      System.out.print(x+", ");
   //     }
    }
}
