package css.odrl.experiment.evaluator.obligation;

import org.springframework.stereotype.Component;

import css.odrl.experiment.model.Obligation;

@Component
public class AnonymizeObligation
        implements ObligationExecutor {

    @Override
    public boolean supports(String type) {
        return "anonymize".equalsIgnoreCase(type);
    }

    @Override
    public void execute(Obligation obligation) {
        System.out.println("Anonymizing data...");
    }
}
