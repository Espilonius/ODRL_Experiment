package com.odrl.demo.evaluator.obligation;

import com.odrl.demo.model.Obligation;
import org.springframework.stereotype.Component;

@Component
public class AnonymizeObligation implements ObligationExecutor{
    @Override
    public boolean supports(String type) {
        return "anonymize".equalsIgnoreCase(type);
    }

    @Override
    public void execute(Obligation obligation) {
        System.out.println("Anonymizing data...");
    }
}
