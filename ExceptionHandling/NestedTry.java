public class NestedTry {
    public static void main(String[] args) {
        int[] A={2,0,5,7,2};
        try { 
            int r=A[0]/A[1];
            try { 
                System.out.println("Result is: "+r);
            }
            catch(ArithmeticException e) { 
                System.out.println("Denominator should not be Zero, try again!"); 
            }
            System.out.println(A[10]); 
        }
        catch(ArrayIndexOutOfBoundsException e) {
                System.out.println("Invalid Index");
        }
        System.out.println("BYE");                                              
    }
}  