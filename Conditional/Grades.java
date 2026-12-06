import java.util.*;
public class Grades {
    public static void main (String args[])
    {
         Scanner sc=new Scanner(System.in);
    
    System.out.print("Enter Your Grades:");
    int x,y,z;
    x=sc.nextInt();
    y=sc.nextInt();
    z=sc.nextInt();
    int sum=x+y+z;
    int avg=sum/3;
if(avg<40){
    System.out.println("Grade: F");
}     
else if(50>avg && avg>=40){
    System.out.println("Grade: D");
    
}
else if(60>avg && avg>=50){
    System.out.println("Grade: C");
}
else if(80>avg && avg>=60){
    System.out.println("Grade: B");

}
else if(100>=avg && avg>=80){
System.out.println("Grade: A");
}
else{
    System.out.println("Insert Correct Marks!");
}
sc.close();
    }
}