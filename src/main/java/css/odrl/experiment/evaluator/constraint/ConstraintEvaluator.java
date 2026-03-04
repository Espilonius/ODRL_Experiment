package css.odrl.experiment.evaluator.constraint;

import css.odrl.experiment.model.AccessRequest;
import css.odrl.experiment.model.Constraint;

public interface ConstraintEvaluator {

    boolean supports(String type);

    boolean evaluate(
        Constraint constraint,
        AccessRequest request
    );
}