package com.cloudeagle.integrationbuilder.controller;

import com.cloudeagle.integrationbuilder.service.CalendlyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private CalendlyService calendlyService;

    @GetMapping("/calendly")
    public String getCalendlyUsers() {

        return calendlyService.fetchCalendlyUsers("YOUR_CALENDLY_API_KEY");
    }
}

