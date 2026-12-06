import java.util.*;
public class Young {
    public static void main (String args[])
    {
         Scanner sc=new Scanner(System.in);

    System.out.println("Enter Your Age:");
    int age=sc.nextInt();
    if(14<=age && age<= 55){
        System.out.println("You are Young!");
    }
    else{
        System.out.println("You are not Young!");
    }
    sc.close();
}
}