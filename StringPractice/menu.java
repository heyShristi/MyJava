
import java.util.Scanner;

public class menu {
    public static void main(String []args){
    Scanner sc=new Scanner(System.in);
    int a, b, choice;
    
    do {
  System.out.println("Enter digits: ");
    System.out.print("Digit a= ");
    a=sc.nextInt();
        
    System.out.print("Digit b= ");
    b=sc.nextInt();

        System.out.println("1. Add");
        System.out.println("2. Sub");
        System.out.println("3. Product");
        System.out.println("4. Div");
        System.out.println("5. Exit");
        
        System.out.print("Enter Your Choice: ");
        choice=sc.nextInt();

        
    switch (choice) {
        case 1:
            System.out.println("Addition is= " + (a+b));
            break;
        case 2:
            System.out.println("Subtraction is= " + (a-b));
            break;
        case 3:
            System.out.println("Product is= " + (a*b));
            break;
        case 4:
            if (b == 0) {
                System.out.println("Cannot be devided by zero");
            }else{
                System.out.println("Division is= " + ((double)a/b));
            }
            break;
        case 5:
            System.out.println("Exiting...");
            break;
        case 6:
            if (b==0) {
            System.out.println("Cannot be performed with 0");
                
            }
            break;
    
        default:
            System.out.println("Invalid Choice!");
            break;
    }

    } while (choice!=5) ;
         
} 
}

