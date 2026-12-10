class Rectangle
{
    private double length;
    private double breadth;

    public Rectangle()
    {
        length=1;
        breadth=1;
    }
    public Rectangle(int l, int b)
    {
        length=l;
        breadth=b;
    }
    public Rectangle(int s)
    {
        length=breadth=s;
    }
    public double setlength(int l)
    {
        if (l>=0)
            return length=l;
        else
            return l=0;
    }
    public double getlength()
    {
        return length;
    }
    public double setbreadth(int b)
    {
        if (b>=0)
            return breadth=b;
        else
            return b=0;
    }
    public double getbreadth()
    {
        return breadth;
    }
    public double area()
    {
        return getlength()*getbreadth();
    }
    public double perimeter()
    {
        return 2*(getlength()+getbreadth());
    }
    public boolean isSquare()
    {
        if (getlength()==getbreadth())
            return true;
        else 
            return false;
    }
}

class Cylinder
{
    private double radius;
    private double height;

     public Cylinder()
    {
        radius=1;
        height=1;
    }
    public Cylinder(double r, double h)
    {
        radius=r;
        height=h;
    }

    public void setRadius(double r)
    {
        if(r>=0)
            radius=r;
        else 
            radius=0;
    }
    public void setHeight(double h)
    {
        if(h>=0)
            height=h;
        else 
            height=0;
    }

    public double totalArea()
    {
        return (2*Math.PI*radius*height)+(2*Math.PI*radius*radius);
    }
    public double volume()
    {
        return Math.PI*radius*radius*height;
    }
}
public class Constructors
{
    public static void main(String[] args)
    {
        Rectangle r=new Rectangle(2,10);
        Cylinder c=new Cylinder(3,-10);

        System.out.println(c.volume());
        //System.out.println(r.area());
 
    }
}
