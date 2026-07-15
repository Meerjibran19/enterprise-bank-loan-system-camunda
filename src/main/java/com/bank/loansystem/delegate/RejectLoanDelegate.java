package com.bank.loansystem.delegate;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component
public class RejectLoanDelegate implements JavaDelegate {

    @Override
    public void execute(DelegateExecution execution) {

        execution.setVariable("approved", false);

        System.out.println("Loan Rejected");

    }
}