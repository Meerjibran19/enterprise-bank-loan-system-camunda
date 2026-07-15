package com.bank.loansystem.service;

import org.springframework.stereotype.Service;

@Service
public class InterestService {

    public double calculateInterest(double salary, double loanAmount) {

        double ratio = loanAmount / salary;

        if (ratio < 5) {
            return 8.0;
        }

        return 12.0;
    }

}