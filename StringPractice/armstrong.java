import java.util.Scanner;
public class armstrong {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

//ARMSTRONG NUMBER
        System.out.println("Enter A Number: ");
        int n=sc.nextInt();
        int m=n;
        int sum=0;
        do
        {
          int r=(n%10);
          sum+=(r*r*r);
          n/=10;
        }while(n>0);
       
        if (sum==m)
        {
            System.out.println("YES!");
        }
        else
        {
            System.out.println("NO!");
        }

//REVERSE A NUMBER
   
// int rev=0;
// int r;
// do
// {
// r=n%10;
// rev=rev*10+r;
// n/=10;
// }while(n>0);
// System.out.println("Reverse="+rev);


//DISPLAY THE DIGITS
     // int r;
    // do{
    //     r=(n%10);
    //     System.out.print(r +"  ");
    //     n/=10;
    // }while(n>0);
    //     System.out.println(n);
    
//NUMBER OF DIGITS
    // long count=0;
    // do{
    //     n/=10;
    //     count++;
    // }while(n>0);
    // System.out.println("No of Digits: "+count);
}

}
