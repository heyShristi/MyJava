class Outer {
    int x=10;
class Inner {
    int y=20;
    void innerDisplay(){
        
        System.out.println(x);
        System.out.println(y);
    }
}
    void outerDisplay() {
        //Creat inner class object inside outer class
        Inner i=new Inner();

        i.innerDisplay();
        System.out.println(i.y); 
    }
}
public class NestedInnerClass {
    public static void main(String[] args) {

        Outer o=new Outer();
        o.outerDisplay();
        //create an inner class object using outer class instance
        Outer.Inner oi=new Outer().new Inner();
        oi.innerDisplay();
    }
} 