package com.odrl.demo.repository;

import com.odrl.demo.model.Policy;
import com.odrl.demo.model.PolicyStore;
import jakarta.annotation.PostConstruct;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import tools.jackson.databind.json.JsonMapper;

import java.io.InputStream;
import java.util.Collections;
import java.util.List;

@Service
public class PolicyRepository {

    private final tools.jackson.databind.json.JsonMapper jsonMapper;
    private List<Policy> policies = Collections.emptyList();

    public PolicyRepository(JsonMapper jsonMapper) {
        this.jsonMapper = jsonMapper;
    }

    @PostConstruct
    public void loadPolicies() {
        try (InputStream inputStream = new ClassPathResource("policies.jsonld").getInputStream()) {
            PolicyStore policyStore = jsonMapper.readValue(inputStream, PolicyStore.class);
            this.policies = policyStore.getPolicies() != null
                    ? policyStore.getPolicies()
                    : Collections.emptyList();
        } catch (Exception e) {
            throw new RuntimeException("Failed to load policies from policies.jsonld", e);
        }
    }

    public Policy getPolicyForResource(String resource) {
        return policies.stream()
                .filter(policy -> policy.getPermission() != null)
                .filter(policy -> resource.equals(policy.getPermission().getTarget()))
                .findFirst()
                .orElse(null);
    }

    public List<Policy> getAllPolicies() {
        return policies;
    }
}