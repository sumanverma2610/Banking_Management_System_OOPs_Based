package services;
import model.Account;
import model.SavingsAccount;
public class BankManager {
    private Account[] accounts;
    private int count;
    public BankManager(int size) {
        accounts = new Account[size];
        count = 0;

    }
    public void addAccount(Account a){
        if(count == accounts.length){
            System.out.println("Storage is Full ");
        }
        else{
            accounts[count] = a;
            count ++;
            System.out.println("Account Added Successfully");
        }
    }
    public void viewAccount(){
        if(count == 0){
            System.out.println("No Account Found");
        }
        else{
            for (int i=0;i<count;i++){
                accounts[i].display();
            }
        }
    }
    public Account searchAccount(int accNo) {
        for (int i = 0; i < count; i++) {
            if (accounts[i].getAccountNo() == accNo) {
                return accounts[i];
            }
        }
        return null ;

    }
    public void deposite(int accNo , double amount){
        Account a = searchAccount(accNo);
        if(a != null){
            ((SavingsAccount) a).deposite(amount);
        }
        else{
            System.out.println("Account is Not Found");
        }
    }
    public void withdraw(int accNo , double amount){
        Account a = searchAccount(accNo);
        if(a != null){
            ((SavingsAccount) a).withdraw(amount);
        }
        else{
            System.out.println("Account is Not Found");
        }
    }
    public void deleteAccount(int accNo) {
        for (int i = 0; i < count; i++) {
            if (accounts[i].getAccountNo() == accNo) {

                for (int j = i; j < count - 1; j++) {
                    accounts[j] = accounts[j + 1];
                }

                accounts[count - 1] = null;
                count--;

                System.out.println("Account Deleted Successfully");
                return;
            }
        }
        System.out.println("Account Not Found");
    }

}

