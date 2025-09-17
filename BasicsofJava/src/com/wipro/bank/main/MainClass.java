package com.wipro.bank.main;

import java.util.Scanner;

import com.wipro.bank.service.BankService;
import com.wipro.bank.exception.BankValidationException;

public class MainClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int tenure = sc.nextInt();
        float principal = sc.nextFloat();
        int age = sc.nextInt();
        sc.nextLine(); // consume newline
        String gender = sc.nextLine();

        BankService service = new BankService();

        try {
            service.calculate(principal, tenure, age, gender);
        } catch (BankValidationException e) {
            System.out.println(e);
        }

        sc.close();
    }
}
