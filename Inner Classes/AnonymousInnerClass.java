interface My {
    void meth1();
}
class Outer {
    public void display() {
        // create anonymous class while creating object
        
        new My() { public void meth1() {System.out.println("Hello meth1");}}.meth1();
        //m.meth1();
    }
}
class AnonymousInnerClass {
    public static void main(String[] args) {
        Outer o=new Outer();
        o.display();
    }
}