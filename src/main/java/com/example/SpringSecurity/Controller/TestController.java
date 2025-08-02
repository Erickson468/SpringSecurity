package com.example.SpringSecurity.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class TestController {

    @GetMapping("/public")
    public String publicEndpoint() {
        return "✅ This is a PUBLIC endpoint";
    }

    @GetMapping("/private")
    public String privateEndpoint() {
        return "🔒 This is a PROTECTED endpoint. You are authenticated.";
    }
}

