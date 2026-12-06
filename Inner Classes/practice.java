class Outer {
    private int x=10;
    void display() {
        
         class Inner {
            void innerDisplay() {
                System.out.println(x);
            }
        }
        
    //object creation is allowed here
    Inner i=new Inner();
    i.innerDisplay();
    }
}
public class practice {
    public static void main(String[] args) {
        Outer o=new Outer();
        o.display();
    }
}
