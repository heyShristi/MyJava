import java.util.Scanner;
public class ArrayPractice2 
{
    public static void main(String [] args)
    {
        Scanner sc=new Scanner(System.in);
        int A[]={3,9,7,8,12,6,0,0,0,0};
        
        //SEARCHING AN ELEMENT
        System.out.print("Enter Key: ");
        int key=sc.nextInt();
       
        for(int i=0; i<A.length; i++)
        {
            if (A[i]==key)
            {
             System.out.println(i);
             System.exit(0);   
            }
        }
        System.out.println("Element not Found");
        
        //DELETING AN ELEMENT
int A[]=new int[10];
   A[0]=5;
   A[1]=9;
   A[2]=6;
   A[3]=10;
   A[4]=12;
   A[5]=7;
   System.out.print("Enter the Index: ");
   int index=sc.nextInt();
   int temp=A[index];

for(int x:A)
   {
      System.out.print(x + ", ");
   }
      System.out.println("");

for(int i=index; i<5; i++)
   {
      A[i]=A[i+1];
   }

for(int x:A)
   {
      System.out.print(x + ", ");
   }

   //REVERSE COPYING ELEMENT

   int A[]={5,8,9,8,7,0,0,0,0,0};
   int B[]=new int[10];
        
   for(int i=1; i<=A.length; i++)
   {
   B[i-1]=A[A.length-i];
   }

   for(int x:A)
   {
    System.out.print(x+", ");
   }System.out.println("");
   for(int y:B)
   {
    System.out.print(y+", ");
   }

    //INCREASING THE SIZE OF ARRAY
    int A[]={5,8,9,8,7};
    int B[]=new int[2*A.length];
    System.out.println(A.length);
    for(int i=0; i<A.length; i++)
    {
        B[i]=A[i];
    }
     A=B;
    System.out.println(A.length);

    //SECOND LARGEST ELEMENT
    int A[] ={3,2,5,12,9,10};  
        int max1, max2;
        max1 = max2 =A[0];

        for (int i=0; i<A.length; i++)
        {
            if (A[i]>max1)
            {
                max2=max1;         //max1=12; max2=5;
               max1=A[i];
            } 
            else if(A[i]>max2 && A[i] != max1)
            {
                max2=A[i];
            }              
      }
     System.out.println("The socond maximum is: "+max2);    

     //INSERTING AN ELEMENT
      int A[]=new int[6];
        A[0]=5;
        A[1]=6;
        A[2]=3;
        A[3]=12;

        int index, key;
        index=2;
        key=9;
        
        for (int i=4; i>=index; i--)
        {
            A[i]=A[i-1];
        }
        A[index]=key;

        for(int x:A)
        {
            System.out.print(x+" ");
        }
    }
}
