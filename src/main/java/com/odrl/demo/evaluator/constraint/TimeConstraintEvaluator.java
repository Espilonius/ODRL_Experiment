package com.odrl.demo.evaluator.constraint;

import com.odrl.demo.model.AccessRequest;
import com.odrl.demo.model.Constraint;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class TimeConstraintEvaluator implements ConstraintEvaluator{
    @Override
    public boolean supports(String type) {
        return "time".equalsIgnoreCase(type);
    }

    @Override
    public boolean evaluate(
            Constraint constraint,
            AccessRequest request) {

        LocalDate today = LocalDate.now();
        LocalDate limit =
                LocalDate.parse(constraint.getValue());

        return today.isBefore(limit);
    }
}
