import java.lang.reflect.*;

class My {
    private int a;
    protected int b;
    public int c;
    int d;

    My(){}
    My(int x, int y) {}

    void display(String s1, String s2) {}
    int show(int x, int y){return 0;}
}
public class ReflectionDemo {
    public static void main(String[] args) {
        Class c=My.class; //definition of a class

        My m=new My();
        Class c1=m.getClass(); //with creating obj: getting definition of a class

        System.out.println(c.getName()+"\n"+c.getSimpleName());


        Field f[]=c.getDeclaredFields();
        for(Field field:f){
            System.out.println(field);
        }

        Constructor con[] = c.getDeclaredConstructors(); 
        for (Constructor ct : con) {
            System.out.println(ct);
        }
        Method meth[]=c.getDeclaredMethods();
        for(Method me : meth){
            System.out.println(me);
        }

        Parameter param[]=meth[0].getParameters();  
        for(Parameter p : param){
            System.out.println(p);
        }
        
    }
}
