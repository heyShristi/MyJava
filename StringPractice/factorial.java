import java.util.Scanner;

public class factorial {
    public static void main(String [] args) {
         Scanner sc=new Scanner(System.in); 

        System.out.println("Enter A Digit: ");
        int n=sc.nextInt();

        // for(int i=1; i <= 10; i++){    
        //     System.out.println(n + "X" + i +"=" +(n*i)); }
        
    //   int sum=0;
    //   for(int i=1; i<=n; i++)
    //   {
    //     sum+=i;
    //   }
    //   System.out.println("Sum= "+sum);
    // }
    int fact=1;
    for(int i=1; i<=n; i++){
        fact*=i;
    }System.out.println("Factorial= "+fact);
}

}
