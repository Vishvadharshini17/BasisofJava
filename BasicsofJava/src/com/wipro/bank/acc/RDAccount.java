package com.wipro.bank.acc;

public class RDAccount extends Account {

    public RDAccount(int tenure, float principal) {
        this.tenure = tenure;
        this.principal = principal;
    }

    @Override
    public float calculateAmountDeposited() {
        return principal * tenure * 12;
    }

    @Override
    public float calculateInterest() {
        return principal * (float)(Math.pow((1 + rateOfInterest / 400), tenure * 4) - 1);
    }

    @Override
    public float calculateMaturityAmount() {
        return calculateAmountDeposited() + calculateInterest();
    }
}
