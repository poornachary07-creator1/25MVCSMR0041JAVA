package labprograms.bankaccount03;
class BankAccount{
    private double balance;

    //setter


    public void setBalance(double balance) {
        if(balance>=0){
            this.balance = balance;
        } else {
            System.out.println("Negative balance not allowed");
        }}
        //getter
    public double getBalance() {
            return balance;

    }
}
public class BankAccountExample {
    public static void main(String[] args){
        BankAccount b1=new BankAccount();

        //setting vaild balace
        b1.setBalance(5000);
        System.out.println("balance"+b1.getBalance());

        //truying to set -ve balance
        b1.setBalance(-2000);

        //balnce should remain unchanged
        System.out.println("Balance"+b1.getBalance());

        //direct access is not allowed
        //b1.setBalance(-5000);//compilation erroe
    }
}
