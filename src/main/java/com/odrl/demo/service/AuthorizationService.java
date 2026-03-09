package com.odrl.demo.service;

import com.odrl.demo.evaluator.PolicyEvaluator;
import com.odrl.demo.model.AccessRequest;
import com.odrl.demo.model.Policy;
import com.odrl.demo.repository.PolicyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthorizationService {
    private final PolicyRepository policyRepository;
    private final PolicyEvaluator evaluator;

    public boolean authorize(AccessRequest request) {

        Policy policy =
                policyRepository.getPolicyForResource(
                        request.getResource()
                );

        if (policy == null)
            return false;

        return evaluator.evaluate(policy, request);
    }
}
