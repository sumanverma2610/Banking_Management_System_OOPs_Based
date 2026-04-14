package main;

import services.BankManager;
import model.SavingsAccount;
import model.Account;
import util.InputUtil;

public class Main{

    public static void main(String[] args) {

        BankManager bank = new BankManager(100);

        while (true) {

            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. View Accounts");
            System.out.println("3. Search Account");
            System.out.println("4. Deposit");
            System.out.println("5. Withdraw");
            System.out.println("6. Delete Account");
            System.out.println("7. Exit");

            int choice = InputUtil.getInt("Enter choice: ");

            switch (choice) {

                // CREATE ACCOUNT
                case 1:
                    int accNo = InputUtil.getInt("Enter Account Number: ");
                    String name = InputUtil.getString("Enter Holder Name: ");
                    double balance = InputUtil.getInt("Enter Initial Balance: ");

                    bank.addAccount(new SavingsAccount(accNo, name, balance));
                    break;

                // VIEW
                case 2:
                    bank.viewAccount();
                    break;

                // SEARCH
                case 3:
                    accNo = InputUtil.getInt("Enter Account Number: ");
                    Account a = bank.searchAccount(accNo);

                    if (a != null) {
                        a.display();
                    } else {
                        System.out.println("Account Not Found");
                    }
                    break;

                // DEPOSIT
                case 4:
                    accNo = InputUtil.getInt("Enter Account Number: ");
                    double amount = InputUtil.getDouble("Enter Amount: ");
                    bank.deposite(accNo, amount);
                    break;

                // WITHDRAW
                case 5:
                    accNo = InputUtil.getInt("Enter Account Number: ");
                    amount = InputUtil.getDouble("Enter Amount: ");
                    bank.withdraw(accNo, amount);
                    break;

                // DELETE
                case 6:
                    accNo = InputUtil.getInt("Enter Account Number: ");
                    bank.deleteAccount(accNo);
                    break;

                // EXIT
                case 7:
                    System.out.println("Thank you for using Bank System");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}