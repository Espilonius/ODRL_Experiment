package css.odrl.experiment.evaluator;

import css.odrl.experiment.model.AccessRequest;
import css.odrl.experiment.model.Permission;
import css.odrl.experiment.model.Policy;
import css.odrl.experiment.service.ConstraintService;
import css.odrl.experiment.service.ObligationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PolicyEvaluator {

    private final ConstraintService constraintService;
    private final ObligationService obligationService;

    public boolean evaluate(
            Policy policy,
            AccessRequest request) {

        Permission p = policy.getPermission();

        if (!p.getTarget().equals(request.getResource()))
            return false;

        if (!p.getAction().equals(request.getAction()))
            return false;

        boolean constraintOk =
            constraintService.evaluate(
                p.getConstraint(),
                request
            );

        if (!constraintOk)
            return false;

        obligationService.execute(p.getObligation());

        return true;
    }
}
