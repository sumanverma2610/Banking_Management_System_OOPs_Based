package model;
import model.Account;
public class SavingsAccount extends Account{

    public SavingsAccount(int accountNo, String holderName, double balance){
        super(accountNo , holderName , balance);
    }

public void deposite(double amount){
        balance += amount;
    System.out.println("Amount is Deposted");
}

public void withdraw(double amount){
        if(balance >=amount){
            balance -= amount;
            System.out.println("Amount is Withdraw");
        }
        else{
            System.out.println("Not suffient balance In Your Account");
        }
}
    @Override
    public void display() {
        System.out.println("Account No:" + accountNo);
        System.out.println("Account holder Name:" + holderName);
        System.out.println("Account Balance:" + balance);

    }
}
