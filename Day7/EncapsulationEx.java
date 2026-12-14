class Bank{

    int balance = 1000;

    public void deposit(int amount){
        balance = balance + amount;
        System.out.println("Amount Deposited :" + amount);
        System.out.println("Balance :" + balance);
    }

    public void checkbalance(){
        System.out.println("Total Balance :" + balance);
    }
}

public class EncapsulationEx {
    public static void main(String[] args) {
      
        Bank bn = new Bank();
        bn.deposit(500);
        bn.checkbalance();
        
    }
}
