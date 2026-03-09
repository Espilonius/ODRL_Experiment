package com.odrl.demo.controller;

import com.odrl.demo.model.AccessRequest;
import com.odrl.demo.service.AuthorizationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/odrl")
@RequiredArgsConstructor
public class PolicyController {

    private final AuthorizationService authorizationService;

    @PostMapping("/access")
    public String access(
            @RequestBody AccessRequest request) {

        boolean allowed =
                authorizationService.authorize(request);

        return allowed ? "ALLOW" : "DENY";
    }
}
