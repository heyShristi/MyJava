import java.util.Scanner;
public class StringPractice {
    public static void main (String []args) {
//          String str1=new String ("Shristi is a good girl");
//         //String str="java";
//         // int l=str1.length();  OR
//         System.out.println(str1.length());

//         System.out.println(str1.contains("is a  "));
        
      
//         //str1=str1.substring(3,6);
//         //System.out.println(str1); 

//         // str1=str1.replace('i','o');
//         // System.out.println(str1); 

//         //System.out.println(str1.startsWith("www"));  //false; //carefull with the cases
//         // System.out.println(str1.startsWith("ri",2)); //true;

//          //System.out.println(str1.charAt(5)); //t;

//         //  for(int i=0;i<str1.length();i++)
//         //  System.out.println(str1.charAt(i));

//         //  String str2="www.youtube.com";
//         //  System.out.println(str2.indexOf('.', 4));
//         //   System.out.println(str2.lastIndexOf('.'));

//       // String str3="Java";
//       // String str4=new String("java");
//       // System.out.println(str3.equalsIgnoreCase(str4)); //true;

//       String str5="java";
//       String str6="python";
//       System.out.println(str5.compareTo(str6)); // -6(j comes 6 digits before p that's why -6 otherwise result will be in +)
       
//       //  int s=65;
//       //  System.out.println(String.valueOf(s));
//        // System.out.println(str1.toUpperCase());

// //char c[]={'a', 'b' , 'c'};
// //str=new String(c);
// // System.out.println(str);     //str resigned afrom java object abnd now pointing towards char array object . string is immutable so created a new object

Scanner sc=new Scanner(System.in);
System.out.println("Enter a String: ");
String str=sc.nextLine();

for (int i = 0; i <str.length(); i++) {
  char ch=str.charAt(i);
  if (ch>=('a'||'A') && ch<=('z' || 'Z')) {
    
  }
  
}System.out.print(str.charAt(i));
 
  }
}