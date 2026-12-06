import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        // System.out.println("Enter A String: ");
        // String str=sc.nextLine();
        // boolean isPalindrome=true;
      
//PALINDROME STRING
        // for( int i = 0; i < str.length() / 2 ; i++)
        //     {
        //     if (str.charAt(i) != str.charAt(str.length() - 1 - i)) {
        //         isPalindrome = false;
        //     } 
        // break;
        //     }
        //     if (isPalindrome) {
        //         System.out.println("true");          
        //     }else{
        //         System.out.println("false");
        //     }

//PALINDROME NUMBER
    
    System.out.println("Enter a Number: ");
    int n=sc.nextInt();
    int m=n;
    int rev=0;

    do
    {
       int r=n%10;
       rev=rev*10+r;
       n/=10;
    }while(n>0);
    
    if (rev==m) {
        System.out.println("Yes");
    }else{
        System.out.println("No");
    }
    }
}
