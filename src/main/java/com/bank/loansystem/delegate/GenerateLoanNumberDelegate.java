package com.bank.loansystem.delegate;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class GenerateLoanNumberDelegate implements JavaDelegate {

    @Override
    public void execute(DelegateExecution execution) {

        String loanId =
                "LN-" +
                        UUID.randomUUID()
                                .toString()
                                .substring(0,8);

        execution.setVariable(
                "loanId",
                loanId
        );

        System.out.println(
                "Loan ID generated : "
                        + loanId
        );
    }
}