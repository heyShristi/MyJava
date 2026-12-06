import java.util.*;
public class SwitchCase {
    public static void main(String args[])
    {
        Scanner scan=new Scanner(System.in);
    //     System.out.print(" Enter the Count!");
    //     int count=scan.nextInt();
    // switch (count) {
    //     case 1:
    //         System.out.println("MON");
    //         break;
    //     case 2:
    //         System.out.println("TUE");
    //         break;
    //     case 3:
    //         System.out.println("WED");
    //         break;
    
    //     default:
    //         System.out.println("Enter A Valid Count!");
    //         break;
    // }

    
    //THESE SWITCH CASES ARE WORKING SAPERATELT , IF THEY'RE RUN TOGETHER IT'S GIVING EXCEPTION!


            //TYPE OF WEBSITE
    //      System.out.println("Type the URL!");
    //      String url=scan.nextLine();
    //      String type=url.substring(url.lastIndexOf(".")+1);

    // switch (type) {
    //     case "com":
    //         System.out.println("Comersial Website");
    //         break;
    //     case "gov":
    //         System.out.println("Government Website");
    //         break;
    //     case "net":
    //         System.out.println("Network");
    //         break;
    //     case "org":
    //         System.out.println("Organisation");
    //         break;
        
    //      default:
    //         System.out.println("Enter A Valid Type!");
    //         break;
    // }

    //     String protocol=url.substring(0, url.lastIndexOf(":"));
    // switch (protocol) {
    //     case "http":
    //         System.out.println("PROTOCOL: Hyper Text Transfer Protocol");
    //         break;
    //     case "ftp":
    //         System.out.println("PROTOCOL: File Transfer Protocol");
    //         break;
    //     case "https":
    //         System.out.println("PROTOCOL: Hyper Text Transfer Protocol Secure");
    //         break;
    
    //     default:
    //         System.out.println("Enter A Valid Protocol!");
    //         break;
    // }

    //MENU FOR ARITHEMATIC OPERATION
    System.out.println("Enter Two NUmbers");
    double a=scan.nextDouble();
    double b=scan.nextDouble();
    scan.nextLine();
    double add=(a+b);
    double sub=(a-b);
    double prod=(a*b);
    double div=(a/b);

    System.out.println("Enter The Task In Words ");
    String opt=scan.nextLine();
switch (opt.trim().toLowerCase()) {
    case "add":
        System.out.print("The Result= "+add);
        break;
    case "sub":
        System.out.print("The Result= "+sub);
        break;
    case "prod":
        System.out.print("The Result= "+prod);
        break;
    case "div":
        System.out.print("The Result= "+div);
        break;
    default:
        System.out.println("Enter Valid Task!");
        break;
}

    }
    
}
