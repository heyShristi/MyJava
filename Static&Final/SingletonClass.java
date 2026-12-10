class CoffeeMachiene {
    private float waterQty;
    private float coffeeQty;
                                                                
    static private CoffeeMachiene my=null;
    private CoffeeMachiene() {
        waterQty=1;
        coffeeQty=1;
    }

    static CoffeeMachiene getInstance() {
        if(my==null)
            my=new CoffeeMachiene();
        return my;
    }
}
public class SingletonClass {
    public static void main(String[] args) {
        CoffeeMachiene c=CoffeeMachiene.getInstance();
        CoffeeMachiene c1=CoffeeMachiene.getInstance();
        System.err.println(c==c1);
        
      }
}
