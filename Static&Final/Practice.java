class Test {
    static private Test t=null;
    private Test() {}

    static int count=0;
    static public Test getInstance() {
        while(count<=5)
            t=new Test();
        count++;
        return t;
    }
}
public class Practice {
    public static void main(String args[]) {
        Test t1=Test.getInstance();
        Test t2=Test.getInstance();
        Test t3=Test.getInstance();
        Test t4=Test.getInstance();
        Test t6=Test.getInstance();
        Test t5=Test.getInstance();
        System.out.println(t1==t2);
    }
}