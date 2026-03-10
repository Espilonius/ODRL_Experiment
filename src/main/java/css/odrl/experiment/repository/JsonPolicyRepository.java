package css.odrl.experiment.repository;

import com.fasterxml.jackson.databind.ObjectMapper;

import css.odrl.experiment.model.Policy;
import css.odrl.experiment.model.PolicyFile;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

@Service
public class JsonPolicyRepository {

    private final ObjectMapper objectMapper = new ObjectMapper();

    private Map<String, Policy> policyMap = new HashMap<>();

    @jakarta.annotation.PostConstruct
    public void loadPolicies() {

        try {

            InputStream is = getClass()
                    .getClassLoader()
                    .getResourceAsStream("policies.json");

            PolicyFile file = objectMapper.readValue(is, PolicyFile.class);

            for (Policy policy : file.getPolicies()) {

                String resource =
                        policy.getPermission().getTarget();

                policyMap.put(resource, policy);
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to load policies", e);
        }
    }

    public Policy getPolicyForResource(String resource) {

        return policyMap.get(resource);

    }
}
