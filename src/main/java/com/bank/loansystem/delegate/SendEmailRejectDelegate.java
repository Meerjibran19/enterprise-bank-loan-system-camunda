package com.bank.loansystem.delegate;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component
public class SendEmailRejectDelegate implements JavaDelegate {

    @Override
    public void execute(DelegateExecution execution) {

        String customerName = (String) execution.getVariable("customerName");
        String loanId = (String) execution.getVariable("loanId");

        System.out.println("====================================");
        System.out.println("Loan Rejected Email");
        System.out.println("Customer : " + customerName);
        System.out.println("Loan ID  : " + loanId);
        System.out.println("Status   : REJECTED");
        System.out.println("====================================");
    }
}