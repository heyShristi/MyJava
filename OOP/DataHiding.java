class Rectangle
{
    private int length;
    private int breadth;

    public int getLength()
    {
        return length;
    }
    public int getBreadth()
    {
        return breadth;
    }
    public int setLength(int l)
    {
        if(length>0)
            return length=l;
        else
            return length=0;
    }
    public int setBreadth(int b)
    {
        return breadth=b;
    }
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
public class DataHiding
{
    public static void main(String[] args)
    {
        Rectangle R1=new Rectangle();
        
        R1.setLength(10);
        R1.setBreadth(4);
     

        System.out.println("Rectangle1: ");
        System.out.print("Area:"+R1.area()+"  ");
        System.out.print("Perimeter:"+R1.perimeter()+"  ");
        System.out.println("IsSquare:"+R1.isSquare());
    }
}