class Test {
    final void show() {System.out.println("Hello");}
}
public class FinalDemo {

    //final variables
    final float PI;
    final int X;

    //initialization in constructor
    public FinalDemo() {X=10;}

    //initialization in instace block
    {
    PI=3.1425f;
    }
    public static void main(String[] args) {
       Test t1=new Test();
       t1.show();
    }
}
