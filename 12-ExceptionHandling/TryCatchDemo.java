class Test {
    public int[] A=new int[5];
    Test(int[] A) {
        this.A=A;
    }
    void meth() {
        try {int r=A[0]/A[1];
        System.out.println("Result is: "+r);}
        catch(ArithmeticException e) {System.out.println("Division by 0");}
    }
    void result() {
        try { System.out.println(A[6]);}
        catch(ArrayIndexOutOfBoundsException e) {System.out.println("Invalid Index");}
    }
}
public class TryCatchDemo {
    public static void main(String[] args) {
        int A[]={10,5,0,6,46};
        Test t=new Test(A);
        t.meth();
        t.result();
        System.out.println("Bye");
    }
}
