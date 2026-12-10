import java.util.Scanner;
public class Arraypractice {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in); 

         //INSERTING A DIGIT
         
    int A[]=new int[10];
    A[0]=5;
    A[1]=9;
    A[2]=6;
    A[3]=10;
    A[4]=12;
    A[5]=7;

    System.out.print(" Enter The Key: ");
    int key=sc.nextInt();
    System.out.print(" Enter The index: ");
    int index=sc.nextInt();

    for(int x:A)
       {
        System.out.print(x+", ");
       }
       System.out.println("");

    for(int i=5; i >= index; i--)
       {    
        A[i+1]=A[i];
       }
        A[index]=key;
        
    for(int x:A)
       {
        System.out.print(x+", ");
       }

    }
} 
