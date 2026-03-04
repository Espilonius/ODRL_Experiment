package css.odrl.experiment.evaluator.obligation;

import css.odrl.experiment.model.Obligation;

public interface ObligationExecutor {

    boolean supports(String type);

    void execute(Obligation obligation);
}
