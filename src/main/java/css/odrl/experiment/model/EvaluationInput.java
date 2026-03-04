package css.odrl.experiment.model;

import lombok.Data;

@Data
public class EvaluationInput {

    private Policy policy;
    private AccessRequest request;
}
