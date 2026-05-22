package FinNovaBank.com;

class BankAccount{
    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String accountNumber;
    public double balance;

    public void deposit(double amount){
        if(amount <= 0){
            throw new IllegalArgumentException("Deposit is not valid");
        }
        balance = balance + amount;
    }

    public void withdraw(double amount){
        if(amount <= 0 && amount > balance){
            throw new IllegalArgumentException("withdraw is not valid");
        }
        balance = balance - amount;
    }
    public double getBalance(){
        return balance;
    }
    public void setBalance(){
        this.balance=balance;
    }

    public String getAccountNumber(){
        return accountNumber;
    }

    public void setAccountNumber(){
        this.accountNumber=accountNumber;
    }
}