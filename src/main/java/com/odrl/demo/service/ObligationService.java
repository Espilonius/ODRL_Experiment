package com.odrl.demo.service;

import com.odrl.demo.evaluator.obligation.ObligationExecutor;
import com.odrl.demo.model.Obligation;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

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
