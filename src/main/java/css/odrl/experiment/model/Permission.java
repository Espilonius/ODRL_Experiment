package css.odrl.experiment.model;

import lombok.Data;

@Data
public class Permission {

    private String target;
    private String action;
    private String assignee;

    private Constraint constraint;
    private Obligation obligation;
}