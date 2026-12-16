public class FinallyDemo {
    static void meth() throws Exception
    {
        try{throw new Exception();}
        finally {System.out.println("Final Mesaagae");}
    }
    public static void main(String[] args) throws Exception {
        meth();
    }
}
