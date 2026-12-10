public class StringPractice {
    public static void main (String []args) {
      String str1=new String ("Shristi is a student");
      System.out.println(str1.length());
      System.out.println(str1.contains("is a  "));
        
      str1=str1.substring(3,13);
      System.out.println(str1); 

      str1=str1.replace('i','o');
      System.out.println(str1); 
      System.out.println(str1.startsWith("www")); //Case-sensitive
      System.out.println(str1.charAt(5));

      for(int i=0;i<str1.length();i++)
        System.out.println(str1.charAt(i));

      String str2="www.youtube.com";
        System.out.println(str2.indexOf('.', 4));
        System.out.println(str2.lastIndexOf('.'));

      String str3="Java";
      String str4=new String("java");
      System.out.println(str3.equalsIgnoreCase(str4)); //true;

      String str5="java";
      String str6="python";
      System.out.println(str6.compareTo(str5)); //6
      
      int s=65;
      System.out.println((char)s);
      
      char c[]={'a', 'b' , 'c'};
      String str=new String(c);
      System.out.println(str);
    }
}