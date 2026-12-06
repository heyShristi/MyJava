import java.util.*;
public class WebsiteType {
    public static void main (String args[])
    {
         Scanner sc=new Scanner(System.in);
    

System.out.print("Type the URL!");
String URL=sc.nextLine();
String str=URL.substring(URL.lastIndexOf(".")+1);


//URL is in heap 
//str==com in HEAP   -THESE ARE  DEU TO RUNTIME IN TERMINAL
//is "com" literal being saved in memory pool ? YES
//WRITING (str=="com") IS NOT WORKING BECAUSE STR IS IN HEAP AND THE com LITERAL IS IN STRING POOL 
System.out.println("DEBUG: The extention found is:"+str);

if(str.equals("com"))
{
    System.out.println("TYPE OF WEBSITE: Comersial Website");
}
else if(str.equals("org")){
    System.out.println("TYPE OF WEBSITE: Organisation");
}
else if(str.equals("gov")){
    System.out.println("TYPE OF WEBSITE: Government Website");
}
else if(str.equals("net")){
    System.out.println("TYPE OF WEBSITE: NETWORK");
}
sc.close();
}
}