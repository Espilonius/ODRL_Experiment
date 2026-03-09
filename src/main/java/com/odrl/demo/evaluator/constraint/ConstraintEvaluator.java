package com.odrl.demo.evaluator.constraint;

import com.odrl.demo.model.AccessRequest;
import com.odrl.demo.model.Constraint;

public interface ConstraintEvaluator {
    boolean supports(String type);

    boolean evaluate(
            Constraint constraint,
            AccessRequest request
    );
}
