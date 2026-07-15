package com.bank.loansystem.delegate;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component
public class CheckCreditScoreDelegate implements JavaDelegate {

    @Override
    public void execute(DelegateExecution execution) {

        Long salary = (Long) execution.getVariable("salary");

        if (salary == null) {
            salary = 0L;
        }

        if (salary >= 50000) {
            execution.setVariable("approved", true);
            System.out.println("Credit Score Check Passed");
        } else {
            execution.setVariable("approved", false);
            System.out.println("Credit Score Check Failed");
        }
    }
}