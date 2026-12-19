package com.order_managemnt_system.user_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserServiceController {
    @GetMapping("/api/users/health")
    public String healthCheck()
    {
        return "User Service is up and Running";
    }
}
