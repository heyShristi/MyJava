import java.util.*;
public class URLtype {
    public static void main (String args[])
    {
         Scanner sc=new Scanner(System.in);
    

System.out.print("Type the URL!");
String URL=sc.nextLine();

//using substring 
String str1=URL.substring(0,URL.indexOf(":"));
if(str1.equals("http"))
{
    System.out.println("URL USED: Hyper Text Transfer Protocol");

}
else if(str1.equals("https")){
    System.out.println("URL USED: Hyper Text Transfer Protocol Secure");

}
else if(str1.equals("ftp")){
    System.out.println("URL USED: File Transfer Protocol");
}
sc.close();
 }
}
//  UPDATE THIS WEBSITE PROGRAM IF ":" & "." IS NOT GIVEN IN THE URL SO THAT IS DOES NOT THROW ANY ERROR   