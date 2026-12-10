class Account1
{
    public String accNo;
    public String name;
    public String add;
    public String phoNo;
    public String DOB;
    public double balance;

    public Account1(){}
    public Account1(String accNo, String name, String DOB)
    {
        this.accNo=accNo;
        this.name=name;
        this.DOB=DOB;
    }
    public Account1(String accNo, String name, String DOB, String add, String phoNo)
    {
        this.accNo=accNo;
        this.name=name;
        this.DOB=DOB;
        this.add=add;
        this.phoNo=phoNo;
    }
    public String getaccNo(){return accNo; }
    public String getName(){ return name; }
    public String getDOB(){ return DOB;}
    public String getPhone(){ return phoNo;}
    public void setPhone(String phone){ phone=phoNo;}
    public String getAdd(){ return add;}
    public void setAdd(String Add){ Add=add;}
    public double getBalance(){ return balance;}

}

class SavingAccount extends Account1
{
    public void deposite(double amt)
    {
        balance+=amt;
    }
    public void withdraw(double amt)
    {
        balance-=amt;
    }
}

class LoanAccount extends Account1
{
    public void payEMI(double amt)
    {
        balance-=amt;
    }
    public void repay(double amt)
    {
        if(balance==amt)
            balance=0;
    }
}

public class Account {
    public static void main(String[] args) {

    }
    
}
