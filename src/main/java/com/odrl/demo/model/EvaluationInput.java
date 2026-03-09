package com.odrl.demo.model;

import lombok.Data;

@Data
public class EvaluationInput {
    private Policy policy;
    private AccessRequest request;
}
