package com.odrl.demo.evaluator.obligation;

import com.odrl.demo.model.Obligation;

public interface ObligationExecutor {
    boolean supports(String type);

    void execute(Obligation obligation);
}
