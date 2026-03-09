package com.odrl.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Permission {
    private String target;
    private String action;
    private String assignee;

    private Constraint constraint;
    private Obligation obligation;
}
