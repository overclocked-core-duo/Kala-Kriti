package com.kalakriti.gatewayservice.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PingAuthController {

    @GetMapping("/api/auth/ping")
    public String ping() {
        return "pong";
    }
}

