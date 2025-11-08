package cloud.retail.platform.auth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Temporary health check controller for Step 2 verification.
 * Actuator provides /actuator/health, but this gives us a simple test endpoint.
 */
@RestController
public class HealthController {

    @GetMapping("/")
    public Map<String, String> root() {
        return Map.of(
            "service", "authentication-service",
            "status", "UP",
            "message", "AuthService is running"
        );
    }
}

