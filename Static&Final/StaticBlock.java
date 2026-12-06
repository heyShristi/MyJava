class Test {
    static {System.out.println("Block 1");}
    static {System.out.println("Block 2");}
}
public class StaticBlock {
    public static void main(String[] args) {
        //static blocks will be executed when class will be loaded
        Test t1=new Test();
    }
}
