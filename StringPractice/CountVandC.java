import java.util.Scanner;
public class CountVandC {
    public static void main(String []args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter A String: ");
        String str=sc.nextLine();
        str=str.toLowerCase();
        int vowelCount=0;
        int constantCount=0;
        int digiCount=0;
        int spaceCount=0;

       for( int i = 0;  i<str.length(); i++){
        char ch=str.charAt(i);
        
            
           if (ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' )
            {
            vowelCount++;
           
           }else if (ch>='a' && ch<='z'){ 
            constantCount++;
           }
           
           else if (ch == ' '){
            spaceCount++;
           }
           int count=str.charAt(i);
           if   (count>='0' && count<='9'){
            digiCount++;
           }

           
        }
        System.out.println("Vowels: " + vowelCount); 
        System.out.println("Constant: " + constantCount); 
        System.out.println("Digits: " + digiCount); 
        System.out.println("Spaces: " + spaceCount); 

        
    }
}
