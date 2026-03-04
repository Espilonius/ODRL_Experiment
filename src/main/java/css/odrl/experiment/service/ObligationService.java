package css.odrl.experiment.service;

import css.odrl.experiment.evaluator.obligation.ObligationExecutor;
import css.odrl.experiment.model.Obligation;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ObligationService {

    private final List<ObligationExecutor> executors;

    public void execute(Obligation obligation) {

        if (obligation == null) return;

        for (ObligationExecutor executor : executors) {
            if (executor.supports(obligation.getType())) {
                executor.execute(obligation);
            }
        }
    }
}
