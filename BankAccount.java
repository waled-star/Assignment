package Guthup;
//Class: A blueprint or template that defines shared attributes and behaviors without holding actual data for a specific account in memory. Example: A Bank Account blueprint specifying that an account has an account number, an owner name, a balance, and actions to deposit or withdraw money
//Object: A concrete instance created from a class in memory with specific values. Example: Ali's account (ACC101, balance 500.0) or Sara's account (ACC102, balance 1200.0)
class BankAccount {
    private String accountNumber;
    private String ownerName;
    private double balance;

    public BankAccount(String accountNumber, String ownerName, double balance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Insufficient funds");
        }
    }

    public void printDetails() {
        System.out.println("Account: " + accountNumber + " | Owner: " + ownerName + " | Balance: " + balance);
    }
}