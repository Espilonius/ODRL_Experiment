package com.odrl.demo.service;

import com.odrl.demo.evaluator.constraint.ConstraintEvaluator;
import com.odrl.demo.model.AccessRequest;
import com.odrl.demo.model.Constraint;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ConstraintService {
    private final List<ConstraintEvaluator> evaluators;

    public boolean evaluate(
            Constraint constraint,
            AccessRequest request
    ) {

        if (constraint == null) return true;

        for (ConstraintEvaluator evaluator : evaluators) {
            if (evaluator.supports(constraint.getType())) {
                return evaluator.evaluate(constraint, request);
            }
        }

        return false;
    }
}
