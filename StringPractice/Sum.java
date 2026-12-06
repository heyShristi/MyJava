import java.lang.*;
import java.util.*;

public class Sum
{
       public static void main(String args[])
     {
        double sum=0;

      	for(int i=0; i<args.length; i++)
        {
          
if(args[i].matches("[0-9\\.]+"))
{
         
         sum+=Double.parseDouble(args[i]);
        
        }
}
        System.out.println("sum is: "+sum);
     }
}