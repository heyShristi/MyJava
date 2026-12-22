class ATM {
    synchronized public void checkBalance(String name){
        System.out.println(name+" is checking account-balance  ");
        try{Thread.sleep(3000);}catch(Exception e){}
    }

    synchronized public void withdraw(String name, double amt) {
        System.out.println(name+ " is withdrawing ammount: "+amt);
        try{Thread.sleep(3000);}catch(Exception e){}
    }
}
class Customer1 extends Thread {
    ATM a;
    String name;
    double amt;

    Customer1(ATM a, String name, double amt){
        this.a=a;  this.name=name; this.amt=amt;
    }

    public void useATM(){
        a.checkBalance(name);
        a.withdraw(name, amt);
    }

    public void run() {useATM();}
}
class Customer2 extends Thread {
    ATM a;
    String name;
    double amt;

    public Customer2(ATM a, String name, double amt){
        this.a=a; this.name=name; this.amt=amt;
    }

    public void useATM(){
        a.checkBalance(name);
        a.withdraw(name, amt);
    }
    
    public void run() {useATM();}
}
public class ATMSystem {
    public static void main(String[] args) {
        ATM a=new ATM();
        Customer1 c1=new Customer1(a,"Shristi",1000);
        Customer2 c2=new Customer2(a,"Kittu",1200);
        c1.start();
        c2.start();
    }
}
