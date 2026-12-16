class LowBalanceException extends Exception {
    public String toString() {
        return "Balance should not be less than 500";
    }
}
public class ExceptionDemo {
    static void meth() {
        try{ throw new LowBalanceException();}
        catch(LowBalanceException e){ System.out.println(e);}
    }
    static void meth1(){ meth();}
    static void meth2(){ meth1();}

    public static void main(String[] args) {
        meth(); 
    }
}