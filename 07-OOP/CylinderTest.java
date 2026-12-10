class Cylinder
{
    public double radius;
    public double height;

    public double lidArea(){
        return 2*Math.PI*radius*radius;
    }
    public double surfaceArea(){
        return 2*Math.PI*radius*height;
    }
    public double TotalArea(){
        return lidArea()+surfaceArea();
    }
    public double volume(){
        return Math.PI*radius*radius*height;
    }
}
public class CylinderTest
{
    public static void main(String[] args)
    {
        Cylinder C=new Cylinder();
        C.height=12.12;
        C.radius=8.12;

        System.out.println("LidArea: "+C.lidArea());
        System.out.println("LidArea: "+C.lidArea());
        System.out.println("LidArea: "+C.lidArea());
        System.out.println("Volume: "+C.volume());
    }
}