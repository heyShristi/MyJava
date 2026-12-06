

class StringStudent {      
      public static void main(String arg[]) {
              //STUDENT CHALLENGE #1

      String str="programmer@gmail.com";
            // //to find whether the id is on gmail or not
            // System.out.println(str.indexOf("gmail"));
            //            //OR
            // System.out.println(str.contains("gmail"));  
            
            // //to find the username and domain name from email
            // System.out.println(str.indexOf("@"));
            // System.out.println(str.substring(0,10));
            // System.out.println(str.lastIndexOf("m"));
            // System.out.println(str.substring(11,20));

            //sir's code

      //  int i=str.indexOf("@");
      //  String uname=str.substring(0, i);
      //  String domain=str.substring(i+1,str.length());
      //  System.out.println("Username:  "+uname);
      //  System.out.println("Domain name:  "+domain);
  
      // System.out.println(domain.startsWith("gmail"));

      // //OR
      // int j=domain.indexOf(".");
      // String sub=domain.substring(0, j);
      // System.out.println(sub.equals("gmail"));

                //STUDENT CHALLENGE #2
             //finding if the number is binary or not
//       int b=1010110;
//       String str5=String.valueOf(b);
//       System.out.println(str5.matches("[01]+"));

//       //no is Hexa-decimal 
//       int h=0x23AC;   //we can take this no directly as a string
//       String str6=String.valueOf(h);
// System.out.println(str6.matches("[A-F0-9]+"));

// //data in date format
//       String str7="03/01/2007";
//       System.out.println(str7.matches("[0-3][0-9]/[0|1][1|2]/[0-9]{4}"));

// String str7="a!b@c#1%2&C";
// str7=str7.replaceAll("[^a-zA-Z0-9]", "");
// System.out.println(str7);

//removng extra spaces
//       String str8="      hey         there i'm   here     !       ";
// str8=str8.replaceAll("\\s +", " ").trim();
// //now finding no of words
// String words[]=str8.split("\\s");
// System.out.println(words.length);

           String s = "Hello";
String s1=s.concat(" World");
System.out.println(s1);
      
}
}