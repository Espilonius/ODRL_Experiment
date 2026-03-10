package css.odrl.experiment.service;

import css.odrl.experiment.evaluator.PolicyEvaluator;
import css.odrl.experiment.model.AccessRequest;
import css.odrl.experiment.model.Policy;
import css.odrl.experiment.repository.JsonPolicyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthorizationService {

    // private final PolicyRepository policyRepository;
    // private final PolicyEvaluator evaluator;

    // public boolean authorize(AccessRequest request) {

    //     Policy policy =
    //         policyRepository.getPolicyForResource(
    //             request.getResource()
    //         );

    //     if (policy == null)
    //         return false;

    //     return evaluator.evaluate(policy, request);
    // }

    private final JsonPolicyRepository policyRepository;
    private final PolicyEvaluator evaluator;

    public boolean authorize(AccessRequest request) {

        Policy policy = policyRepository.getPolicyForResource(request.getResource());

        if (policy == null)
            return false;

        return evaluator.evaluate(policy, request);
    }
}
