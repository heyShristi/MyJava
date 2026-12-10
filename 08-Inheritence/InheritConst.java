class Super{
    void Meth1() {System.out.println("Super Meth1");}
    public void Meth2() {System.out.println("Super Meth2");}
}
class Sub extends Super{
    @Override
    void Meth2() {System.out.println("Sub Meth2");}
    public void Meth3() {System.out.println("Sub Meth3");}
}

public class InheritConst {
    public static void main(String[] args) {
        Sub s=new Sub();
        s.Meth2();
        
        
    }
    
    
}