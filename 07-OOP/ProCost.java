class Product
{
    private long itemNo;
    private String name;
    private double prize;
    private int qty;

    public Product(long itemNo)
    {
        this.itemNo=itemNo;
    }
    public Product(String n, int q)
    {
        name=n;
        qty=q;
    }

    public void setQty(int q)
    {
        qty=q;
    }
    public void setPrize(double p)
    {
        prize=p;
    }

    public String getName()
    { return name;}

    public long getItemNo()
    { return itemNo=123777;}
    
      public int getQty()
    { return qty;}
    
    public double getPrize()
    { return prize;}

    public String toString()
    {
        return "Item No: "+itemNo+"\n"+"Name: "+name+"\n"+"Prize: "+prize+"\n"+
        "Quantity: "+qty;
    }
    public double total()
    {
        return prize*qty;
    }
}
class Customer
{
    private String custId;
    private String name;
    private String add;
    private String phono;

     public Customer(String phono)
    {
        this.phono=phono;
    }
    public Customer(String custId, String name)
    {
        this.custId=custId;
        this.name=name;
    }
    public Customer(String name, String phono, String add)
    {
        this.name=name;
        setadd(add);
        setphono(phono);
    }

    public String getid() {return custId;}
    public String getname() {return name;}
    public String getadd() {return add;}
    public String getphono() {return phono;}

    public void setadd(String add)
    {
        this.add=add;
    }
    public void setphono(String phono)
    {
        this.phono=phono;
    }
   
}

public class ProCost
{
    public static void main(String[] args)
    {
        Product p=new Product("Tshirt", 2);
        System.out.println("Details"+"\n"+p.toString());
        System.out.println(p.total());
    }
}