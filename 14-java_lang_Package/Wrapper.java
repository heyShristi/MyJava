public class Wrapper {
    public static void main(String[] args) {
        
        Object o1=new Object();
        Object o2=o1;
        System.out.println(o1.equals(o2));

        Boolean g=Boolean.valueOf(true);
        //Auto-unboxing
        Float f=Float.valueOf("12.45");
        float x=f;
        float y=f.floatValue();

        //Auto-boxing
        int i=10;
        Integer j=Integer.valueOf(i);

        //Integer-class
        Integer a=10;
        int b=Integer.valueOf(a);
        System.out.println(a.equals(b)); //true
        System.out.println(a==b); //true
        //Integer c=Integer.valueOf("12a"); //NumberFormatException
        Integer d=Integer.decode("0xA6");
        Integer e=Integer.reverse(1234); //1260388352
        System.out.println(Integer.reverseBytes(128)==Integer.MIN_VALUE);
        System.out.println(Integer.rotateLeft(1234, 2)); //4936

        //Float-class
        float f1=12.5f;
        Float f2=12.5f/0;
        Float f3=(float)MathExamples.sqrt(-1);
        System.out.println(f2==Float.NEGATIVE_INFINITY); //false
        System.out.println(f3.isNaN());

        
    }
}