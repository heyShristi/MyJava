//Unchecked Exception
class InvalidOrderStateException extends RuntimeException {
    public InvalidOrderStateException(String msg) {
        super(msg);
    }
}
public class Order {
    private String status="SHIPPED";

    public void cancel(){
        if("SHIPPED".equals(status))
            throw new InvalidOrderStateException("Shipped orders cannot be cancelled. Try after the the order is delivered. ");
        status="CANCELLED";
    }
    public static void main(String[] args) {
        Order o=new Order();
        o.cancel(); //compiles fine, exception at runtime
    }
}
