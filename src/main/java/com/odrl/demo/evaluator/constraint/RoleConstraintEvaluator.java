package com.odrl.demo.evaluator.constraint;

import com.odrl.demo.model.AccessRequest;
import com.odrl.demo.model.Constraint;
import org.springframework.stereotype.Component;

@Component
public class RoleConstraintEvaluator implements ConstraintEvaluator{
    @Override
    public boolean supports(String type) {
        return "role".equalsIgnoreCase(type);
    }

    @Override
    public boolean evaluate(
            Constraint constraint,
            AccessRequest request) {

        return constraint.getValue()
                .equals(request.getRole());
    }
}
