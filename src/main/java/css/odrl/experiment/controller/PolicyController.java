package css.odrl.experiment.controller;

import css.odrl.experiment.model.AccessRequest;
import css.odrl.experiment.service.AuthorizationService;
import lombok.RequiredArgsConstructor;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/odrl")
@RequiredArgsConstructor
public class PolicyController {

    // private final PolicyEvaluator evaluator;

    // @PostMapping("/evaluate")
    // public String evaluate(
    // @RequestBody EvaluationInput input
    // ) {

    // boolean allowed =
    // evaluator.evaluate(
    // input.getPolicy(),
    // input.getRequest()
    // );

    // return allowed ? "ALLOW" : "DENY";
    // }

    private final AuthorizationService authorizationService;

    @PostMapping("/access")
    public String access(
            @RequestBody AccessRequest request,
            Authentication authentication) {

        String role = authentication.getAuthorities()
                .iterator()
                .next()
                .getAuthority();

        request.setRole(role);

        if (authorizationService.authorize(request)) return "ALLOW";

        return "DENY";
    }
}
