
import java.util.Scanner;

public class evenOdd {
    public static void main(String []args) {
    Scanner sc=new Scanner(System.in);

    int a, count;
    System.out.print("Input a Number: ");
    a=sc.nextInt();
    
    if (a%2==0) {
        System.out.println("Even Number.");
    }else{
        System.out.println("odd Number.");

    }

    }
    
}
