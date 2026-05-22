package FinNovaBank.com;

class Customer extends Person {
    public String accountNumber;
    public double balance;
    public boolean loanTaken;
    public double salary;

    public Customer(int personid, String name, String phoneNumber, double salary, boolean loanTaken, double balance, String accountNumber) {
        super(personid, name, phoneNumber);
        this.salary = salary;
        this.loanTaken = loanTaken;
        this.balance = balance;
        this.accountNumber = accountNumber;
    }

    public String getAccountNumber(){
        return accountNumber;
    }
    public void setAccountNumber(){
        this.accountNumber=accountNumber;
    }

    public Double getSalary(){
        return salary;
    }

    public void setSalary(){
        this.salary=salary;
    }

    public Boolean isLoanTaken(){
        return loanTaken;
    }

    public void setLoanTaken(){
        this.loanTaken=loanTaken;
    }

    public Double getbalance()
    {
        return balance;

    }

    public void setBalance(){
        this.balance=balance;
    }

    @Override
    void displayDetails() {
        System.out.println("Customer Details");
        System.out.println("------------------");
        System.out.println("Person ID: " + getPersonid());
        System.out.println("Name: " + getName());
        System.out.println("Phone Number: " + getPhoneNumber());
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Loan Taken: " + loanTaken);
        System.out.println("Salary: " + salary);
    }
}
