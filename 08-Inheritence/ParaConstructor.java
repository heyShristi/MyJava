class Rectangle{
    public int l;
    public int b;
    public Rectangle()
    {
        l=b=1;
    }
    public Rectangle(int x, int y)
    {
        l=x;
        b=y;
    }
}
class Cylinder extends Rectangle{
    public int height;

    public Cylinder()
    {
        height=1;
    }
    public Cylinder(int x)
    {
        height=x;
    }
    public Cylinder(int x, int y, int z)
    {
        super(x,y);
        height=z;
    }
    public int vol()
    {
        return l*b*height;
    }
}
public class ParaConstructor {
    public static void main(String[] args) {
        Cylinder c=new Cylinder(10,20,10);
        System.out.println(c.vol());
    }
}
