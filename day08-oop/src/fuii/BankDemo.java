package fuii;

class DepositThread extends Thread
{
    BankDemo account;
    int Deposit_amount;
    String message;
    DepositThread(BankDemo account,int amount,String message){
        this.message=message;
        this.account=account;
        this.Deposit_amount=amount;
    }
    public void run()
    {
        account.Deposit(Deposit_amount,message);
    }
}
public class BankDemo
{
    static int balance=1000;
    BankDemo() {
        DepositThread first,second;
        first=new DepositThread(this,2000,"#1  ");
        second=new DepositThread(this,3000,"\t\t\t\t#2  ");
        first.start();
        second.start();
        try {
            first.join();
            second.join();
        }catch(InterruptedException e){}
        System.out.println("____________________");
        System.out.println("final balance is "+balance);
    }
    void Deposit(int amount,String name)
    {
        int bal;
        System.out.println(name+"trying to deposit "+amount);
        System.out.println(name+"getting balance");
        bal=getBalance();
        System.out.println(name+"balance got is "+balance);
        bal+=amount;
        System.out.println(name+"setting balance--");
        setBalance(bal);
        System.out.println(name+"new balance set to "+balance);
    }
    int getBalance(){
        try {
            Thread.sleep(2000);
        }catch(InterruptedException e){};
        return balance;
    }
    void setBalance(int bal)
    {
        try{
            Thread.sleep(2000);
        }catch(InterruptedException e){};
        balance=bal;
    }
    public static void main(String[] args)
    {
        new BankDemo();
    }
}
