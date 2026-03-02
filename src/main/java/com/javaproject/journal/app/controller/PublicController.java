package com.javaproject.journal.app.controller;

import com.javaproject.journal.app.entry.UserEntity;
import com.javaproject.journal.app.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
public class PublicController {

    @Autowired
    private UserService userService;
    @GetMapping("/health-check")
    public String healthcheck(){
        return "OK";
    }

    @PostMapping("/userAdd")
    public boolean createUser(@RequestBody UserEntity user){
        return userService.saveNewUser(user);
    }
}
