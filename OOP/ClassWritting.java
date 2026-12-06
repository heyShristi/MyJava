class Circle
    {
        public double radius;

        public double area()
        {
            return Math.PI*radius*radius; 
        }
        public double perimeter()
        {
            return 2*Math.PI*radius;
        }
        public double circumfarence()
        {
            return perimeter();
        }
    }
public class ClassWritting
{
    public static void main(String[] args)
    {
        Circle C=new Circle();
        Circle C1=new Circle();
        C.radius=1.5;
        C1.radius=2.5;
        System.out.println(C.circumfarence());
        System.out.println(C.area());
    }
}
