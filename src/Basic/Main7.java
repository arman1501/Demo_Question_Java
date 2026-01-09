package Basic;

class BankAccount{
    private int balance;

    void deposit(int balance){
        this.balance += balance;
        System.out.println("Deposited balance: " + balance);
    }

    void withdraw(int balance){
        if (this.balance<balance){
            System.out.println("insufficient balance");
        }else {
            this.balance-=balance;
            System.out.println("Withdrew balance: " + balance);
        }
    }

    void getBalance(){
        System.out.println("Account balance: " + balance);
    }

}

public class Main7 {
    public static void main(String[] args) {
        BankAccount bn = new BankAccount();
        bn.deposit(400);
        bn.deposit(100);
        bn.withdraw(300);
        bn.withdraw(400);
        bn.getBalance();
    }
}
