package css.odrl.experiment.controller;

import css.odrl.experiment.evaluator.PolicyEvaluator;
import css.odrl.experiment.model.AccessRequest;
import css.odrl.experiment.model.EvaluationInput;
import css.odrl.experiment.service.AuthorizationService;
import lombok.RequiredArgsConstructor;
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
    //     @RequestBody EvaluationInput input
    // ) {

    //     boolean allowed =
    //         evaluator.evaluate(
    //             input.getPolicy(),
    //             input.getRequest()
    //         );

    //     return allowed ? "ALLOW" : "DENY";
    // }

    private final AuthorizationService authorizationService;

    @PostMapping("/access")
    public String access(
            @RequestBody AccessRequest request) {

        boolean allowed =
            authorizationService.authorize(request);

        return allowed ? "ALLOW" : "DENY";
    }
}
