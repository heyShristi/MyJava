class InvalidAmmountException extends Exception {
    InvalidAmmountException(String msg) {
        super(msg);
    }
}
class Account {
    private long accNo;
    private double balance;

    double getBalance() {
        return balance;
    }

    Account(long accNo, double balance) {
        this.accNo=accNo;
        this.balance=balance;
    }

    synchronized void deposite(String name, double amt) throws InvalidAmmountException {
        double deposite=amt;
        if(deposite<0){
           throw new InvalidAmmountException("Invalid deposite ammount! Try with a valid ammount.");
        }else {
            balance+=deposite;
            System.out.println(name+"'s deposite is successfully done!\nCurrent Balance: "+getBalance());
        }
    }

    synchronized void withdraw(String name, double amt) throws InvalidAmmountException {
        double withdraw=amt;
        if(withdraw>balance){
           throw new InvalidAmmountException("Insufficient balance! Try with valid ammount.");
        }else if(withdraw<0){
           throw new InvalidAmmountException("Invalid amount count! Try with valid ammount.");
        }
        else {
            balance-=withdraw;
            System.out.println(name+"'s withdraw Successfull!\nCurrent Balance: "+getBalance());
        }
    }
}

class Customer extends Thread{
    
    Account acc;
    String name;
    double amt;
    
    Customer(Account acc, String name, double amt){
        this.acc=acc;
        this.name=name;
        this.amt=amt;
    }

    public void run() {
       try{
        acc.withdraw(name, amt);
        acc.deposite(name, amt);
       }
       catch(InvalidAmmountException e){System.out.println(e);}
    }
}

public class BankAccountSimulator {
    public static void main(String[] args) {
        Account acc=new Account(456676,1000);

        Customer c1=new Customer(acc, "John",-200);
        Customer c2=new Customer(acc, "Smith",500);

        c1.start();
        c2.start();
    }
}