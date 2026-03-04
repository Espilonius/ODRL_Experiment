package css.odrl.experiment.evaluator.constraint;

import css.odrl.experiment.model.AccessRequest;
import css.odrl.experiment.model.Constraint;
import java.time.LocalDate;
import org.springframework.stereotype.Component;

@Component
public class TimeConstraintEvaluator
        implements ConstraintEvaluator {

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