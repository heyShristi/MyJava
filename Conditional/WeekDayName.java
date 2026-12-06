import java.util.*;
public class WeekDayName {
    public static void main (String args[])
    {
         Scanner sc=new Scanner(System.in);
    

System.out.print("Insert a day no: ");
int day=sc.nextInt();
if(day==1){
System.out.print("Monday");
}
else if(day==2){
System.out.print("Tuesday");
}
else if(day==3){
System.out.print("Wednesday");
}
else if(day==4){
System.out.print("Thursday");
}
else if(day==5){
System.out.print("Friday");
}
else if(day==6){
System.out.print("Saturday");
}
else if(day==7){
System.out.print("Sunday");
}
else{
    System.out.println("Insert a valid day count!");
}
sc.close();
    }
}