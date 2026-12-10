class StringStudentChallenges {      
      public static void main(String arg[]) {
            //STUDENT CHALLENGE #1
            String str="programmer@gmail.com";
            int i=str.indexOf("@");

            String uname=str.substring(0, i);
            String domain=str.substring(i+1,str.length());

            System.out.println("Username:  "+uname);
            System.out.println("Domain name:  "+domain);
            System.out.println(domain.startsWith("gmail"));

      //OR
      int j=domain.indexOf(".");
      String sub=domain.substring(0, j);
      System.out.println(sub.equals("gmail"));

            //STUDENT CHALLENGE #2
      //finding if the number is binary or not

      int b=1010110;
      String str1=String.valueOf(b);
      System.out.println(str1.matches("[01]+"));

      //Hexa-decimal 
      int h=0x23AC;   //or use String
      String str6=String.valueOf(h);
      System.out.println(str6.matches("[A-F0-9]+"));
      
      //Date-Format
      String str2="03/01/2007";
      System.out.println(str2.matches("[0-3][0-9]/[0|1][1|2]/[0-9]{4}"));

      //Remove special char
      String str3="a!b@c#1%2&C";
      str3=str3.replaceAll("[^a-zA-Z0-9]", "");
      System.out.println(str3);
      
      //Removng extra spaces
      String str4="      hey        there !       ";
      str4=str4.replaceAll("\\s +", " ").trim();
      System.out.println(str4);
      
      //Finding no of words
      String words[]=str4.split("\\s");
      System.out.println(words.length);
      
      //Concatination
      String str5 = "Hello";
      String s1=str5.concat(" World");
      System.out.println(s1); 

   }
}