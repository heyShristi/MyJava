class Test {
    String name;
    static String clg="Univ";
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
        t1.name="Harsh";
        t1.clg="VRG";

    
        System.out.println(t1.name);
        System.out.println(t2.name);
        System.out.println(t1.clg);
        System.out.println(t1.clg);
    }
}