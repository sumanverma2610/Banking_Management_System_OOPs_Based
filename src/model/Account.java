package model;

 abstract public class Account {
     protected int accountNo ;
     protected  String holderName;
     protected double balance ;

     public Account(int accountNo, String holderName , double balance){
         this.accountNo = accountNo;
         this.holderName = holderName;
         this.balance = balance ;

     }
     public abstract void display();
     public int getAccountNo(){
         return accountNo;
     }
     public String getHolderName(){
         return holderName ;
     }
     public double getBalance(){
         return balance;
     }

}
