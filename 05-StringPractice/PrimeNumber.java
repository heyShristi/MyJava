import java.util.Scanner;
public class PrimeNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        System.out.println("Enter A Number: ");
        int num=sc.nextInt();
        boolean isPrime=true;

        if (num<=1) {
            isPrime=true;
        }
        
        for (int i=2; i<=num/2; i++) {
            if (num%i==0) {
                isPrime=false;
            }
        }
        
        if (isPrime) {
            System.out.println("Number is Prime.");
        }else{
            System.out.println("Number is not Prime.");
        }
    }
}