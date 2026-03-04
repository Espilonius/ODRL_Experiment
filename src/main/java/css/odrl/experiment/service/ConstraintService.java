package css.odrl.experiment.service;

import css.odrl.experiment.evaluator.constraint.ConstraintEvaluator;
import css.odrl.experiment.model.AccessRequest;
import css.odrl.experiment.model.Constraint;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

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
