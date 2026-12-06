class Rectangle
{
    public int length;
    public int breadth;

    public int area()
    {
        return length*breadth;
    }
    public int perimeter()
    {
        return 2*(length+breadth);
    }
    public boolean isSquare()
    {
        if(length==breadth)
            return true;
        else
            return false;
    /*OR we can use "return length==breadth;" directly */
    }
}
public class RectangleTest
{
    public static void main(String[] args)
    {
        Rectangle R1=new Rectangle();
        Rectangle R2=new Rectangle();
        R1.length=4;
        R2.length=5;
        R1.breadth=2;
        R2.breadth=5;

        System.out.println("Rectangle1: ");
        System.out.print("Area:"+R1.area()+"  ");
        System.out.print("Perimeter:"+R1.perimeter()+"  ");
        System.out.println("IsSquare:"+R1.isSquare());

        System.out.println("Rectangle2: ");
        System.out.print("Area:"+R2.area()+"  ");
        System.out.print("Perimeter:"+R2.perimeter()+"  ");
        System.out.println("IsSquare:"+R2.isSquare());
    }
}