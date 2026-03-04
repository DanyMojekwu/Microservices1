package com.example.orderapplication.controller;

import com.example.orderapplication.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    @GetMapping("/{id}/validate")
    public Map<String, Boolean> validate(@PathVariable Long id) {
        boolean valid = userService.validateUser(id);
        return Map.of("valid", valid);
    }
}


