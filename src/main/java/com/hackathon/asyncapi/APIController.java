package com.hackathon.asyncapi;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class APIController {

    @GetMapping("/async-save")
    @Cacheable("/items")
    public String asyncSave() {
        simulateSlowCall();
        return "async-save";
    }

    private void simulateSlowCall() {
        System.out.println("simulateSlowCall");
        try {
            Thread.sleep(2000); // 2 seconds – to clearly see caching effect
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
