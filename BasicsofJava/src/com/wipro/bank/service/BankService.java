package com.wipro.bank.service;

import com.wipro.bank.acc.Account;
import com.wipro.bank.acc.RDAccount;
import com.wipro.bank.exception.BankValidationException;

public class BankService {

    public boolean validData(float principal, int tenure, int age, String gender) throws BankValidationException {
        if (principal >= 500 && (tenure == 5 || tenure == 10)) {
            return true;
        } else {
            throw new BankValidationException();
        }
    }

    public void calculate(float principal, int tenure, int age, String gender) throws BankValidationException {
        if (validData(principal, tenure, age, gender)) {
            Account account = new RDAccount(tenure, principal);
            account.setInterest(age, gender);

            float interest = account.calculateInterest();
            float deposited = account.calculateAmountDeposited();
            float maturityAmount = account.calculateMaturityAmount();

            System.out.printf("%.2f\n", interest);
            System.out.printf("%.2f\n", deposited);
            System.out.printf("%.2f\n", maturityAmount);
        }
    }
}
