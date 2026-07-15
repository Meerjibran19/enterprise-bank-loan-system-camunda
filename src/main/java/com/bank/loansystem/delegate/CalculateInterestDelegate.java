package com.bank.loansystem.delegate;

import com.bank.loansystem.service.InterestService;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component
public class CalculateInterestDelegate implements JavaDelegate {

    private final InterestService interestService;

    public CalculateInterestDelegate(InterestService interestService) {
        this.interestService = interestService;
    }

    @Override
    public void execute(DelegateExecution execution) {

        Long salary =
                (Long) execution.getVariable("salary");

        Long loanAmount =
                (Long) execution.getVariable("loanAmount");

        double interestRate =
                interestService.calculateInterest(
                        salary.doubleValue(),
                        loanAmount.doubleValue()
                );

        execution.setVariable(
                "interestRate",
                interestRate
        );

        System.out.println(
                "Interest calculated successfully"
        );
    }
}