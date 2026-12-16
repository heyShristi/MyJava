class NegativeDmentionException extends Exception {
    public String toString() {return "Dimension cannot be negative";}
}
public class ThrowThrowsDemo {
    static int area (int l, int b) throws NegativeDmentionException{
        if (l<0||b<0)
            throw new NegativeDmentionException();
       return l*b;
    }
    static void meth() throws NegativeDmentionException{
        System.out.println("Area is: "+area(-5,10 ));
    }
        public static void main(String[] args) {
           try{ meth();}
           catch(Exception e){System.out.println(e);}
        }
}
