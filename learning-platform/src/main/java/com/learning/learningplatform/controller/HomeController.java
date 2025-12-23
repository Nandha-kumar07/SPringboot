package com.learning.learningplatform.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home(Principal principal) {
        if (principal != null) {
            return "Welcome, " + principal.getName() + "!" +
                   "<br><a href='/api/courses'>View Courses</a>" +
                   "<br><a href='/logout'>Logout</a>";
        }
        return "Welcome to the Learning Platform! <br>Register at /api/users/register or login using Basic Auth.";
    }
}
