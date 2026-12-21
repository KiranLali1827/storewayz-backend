package com.storewayz;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController                      // "I am a waiter: I answer web requests"
public class HelloController {

    @GetMapping("/hello")            // "When someone opens GET /hello, run this"
    public String hello() {
        return "Hello StoreWayz! 🛒 Backend is alive.";
    }
}