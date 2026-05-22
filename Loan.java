package FinNovaBank.com;

import java.util.Scanner;

class Loan{
    public int loanId;
    public String loanType;
    public Double principalAmount;
    public Double rateOfInterest;
    public int timeInYears;

    public Loan(int loanId, String loanType, Double principalAmount, Double rateOfInterest, int timeInYears) {
        this.loanId = loanId;
        this.loanType = loanType;
        this.principalAmount = principalAmount;
        this.rateOfInterest = rateOfInterest;
        this.timeInYears = timeInYears;
    }

    public void calculateSimpleIntrest(){
        Scanner s = new Scanner(System.in);
        int p =s.nextInt();
        int r = s.nextInt();
        int t = s.nextInt();
        System.out.println("Simple Intrest = " + (p * r * t / 100));
    }

    public void calculateCompoundInterest(){
        Scanner s = new Scanner(System.in);
        int p =s.nextInt();
        int r = s.nextInt();
        int t = s.nextInt();
        System.out.println("Compound Intrest = " + (p * r * t / 100));
    }

    public void displaDetails(){
        System.out.println("loanType = " + loanType);
        System.out.println("loanId = " + loanId);
        System.out.println("principalAmount = " + principalAmount);
        System.out.println("rateOfInterest = " + rateOfInterest);
        System.out.println("timeInYears = " + timeInYears);
    }
}