class InsufficientFundsException extends Exception{
    public InsufficientFundsException(String msg) {
        super(msg);
    }
    public InsufficientFundsException(String msg, Throwable cause){
        super(msg,cause);
    }

}
class Account {
    public long Balance=0;
    public Account(long Balance) {this.Balance=Balance;}

    public void withdraw(long amount) throws InsufficientFundsException {
        if(amount>Balance)
            throw new InsufficientFundsException("Insufficient Balance!\nCurrent Balance: "+Balance);
        Balance-=amount;
        System.out.println("Withdrawal Successfull\nCurrent Blance: "+Balance);
    }
}
public class BankAccount {
    public static void main(String[] args) {
        Account A=new Account(1000);
        try{
            A.withdraw(1500);
        }catch(InsufficientFundsException e) {
            System.out.println("Transaction Failed! "+e.getMessage());
        }
    }
}
