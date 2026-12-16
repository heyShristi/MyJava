class BalanceException extends Exception {
    public String toString() {
        return "LOW BALANCE!\nYou don't have enough balance for the payment.";
    }
}
public class Balance {
    static  long balance;

    static void setBalance(int b){balance=b;}
    
    static String withdraw(long amt) throws BalanceException {
        if(amt>balance){
            System.out.println("Current Balanace: "+balance);
            throw new BalanceException();
        }
        
        balance-=amt;
        System.out.println("Current Balanace: "+balance);
        return "Payment Successfull!";
        
    }
    
    public static void main(String[] args) throws BalanceException {
        Balance.setBalance(4000);
        try{
            
            System.out.println(Balance.withdraw(4000));
        }
        catch(BalanceException e){System.out.println(e);}
        
    }
}
