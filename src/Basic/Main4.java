package Basic;

class InsuffeientFundsException extends Exception{
    InsuffeientFundsException(String massage){
        super(massage);
    }
}

class Wallet{
    private int balance;

    Wallet(int balance){
        this.balance = balance;
    }

    void spend(int amount) throws InsuffeientFundsException{
        if(balance < amount) throw new InsuffeientFundsException("Insufficient balance!");
        else {
            balance -= amount;
            System.out.println("Used amount: "+ amount);
        }
    }
}



public class Main4 {
    public static void main(String[] args) {

        Wallet wallet = new Wallet(500);

        try{
            wallet.spend(200);
            wallet.spend(350);

        } catch (InsuffeientFundsException e){
            System.out.println(e.getMessage());
        }
    }
}
