package css.odrl.experiment.evaluator.constraint;

import css.odrl.experiment.model.AccessRequest;
import css.odrl.experiment.model.Constraint;
import org.springframework.stereotype.Component;

@Component
public class RoleConstraintEvaluator implements ConstraintEvaluator {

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
