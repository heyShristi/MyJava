class Outer {
    static int x=10;
    int y=20;

    static class Inner {
        void display() {
            System.out.println(x); // access only static members of OuterClass
        }
    }
}
class StaticInnerClass {
    public static void main(String[] args) {
        // access inner class
        Outer.Inner i=new Outer.Inner();
        i.display();
        
    }
}