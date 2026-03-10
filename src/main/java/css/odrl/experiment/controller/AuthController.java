package css.odrl.experiment.controller;

import css.odrl.experiment.security.JwtUtil;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> body) {

        String username = body.get("username");
        String role = body.get("role");

        String token = JwtUtil.generateToken(username, role);

        return Map.of("token", token);
    }
}