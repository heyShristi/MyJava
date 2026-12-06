class Outer {
    void display() {
        //create inner class inside outer class method
        class Inner {
            void innerDisplay() {
                System.out.println("HELLO From Inner Class");
            }
        }
        
    //object creation is allowed here
    Inner i=new Inner();
    i.innerDisplay();
    }
}
public class LocalInnerClass {
    public static void main(String[] args) {
        Outer o=new Outer();
        o.display();
    }
}
