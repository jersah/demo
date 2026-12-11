package com.example.demo.api;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @GetMapping("/oppen")
    public String oppen() {
        System.out.println("träffa öppen");
        return "Öppen endpoint fungerar!";
    }

    @GetMapping("/skyddad")
    @PreAuthorize("hasRole('READER')")
    public String skyddad(Authentication auth) {
        return "Inloggad via PEP som: " + auth.getName() + " med roller: " + auth.getAuthorities();
    }
}
