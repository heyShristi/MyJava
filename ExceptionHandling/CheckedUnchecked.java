import java.io.*;
public class CheckedUnchecked {
    static void meth() {
        //checked exception
        try { FileInputStream fi=new FileInputStream("My.txt"); }
        catch(FileNotFoundException e) {System.out.println(e.getMessage());}
    }
    static void meth1() {
        //unchecked exception
        try{ 
            System.out.println(10/0);}  //runtime error 
        catch(Exception e) {
            System.out.println(e.getMessage());}
    }
    static void meth2() {meth1();}
    static void meth3() {meth2();}
    public static void main(String[] args) {
       meth3();
       meth();
       System.out.println("Bye");
    
    }
}
