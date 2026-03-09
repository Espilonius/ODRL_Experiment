package com.odrl.demo.model;

import lombok.Data;

@Data
public class AccessRequest {
    private String user;
    private String role;
    private String resource;
    private String action;
}
