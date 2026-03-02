package com.javaproject.journal.app.controller;

import com.javaproject.journal.app.entry.UserEntity;
import com.javaproject.journal.app.repository.UserRepository;
import com.javaproject.journal.app.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")

public class UserController {


    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;
    @GetMapping
    public List<UserEntity> getalluser(){
        return userService.findAllUser();
    }


    @PutMapping("/updateUser")
    public ResponseEntity<?> updateUser(@RequestBody UserEntity user){
        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        String username= authentication.getName();
        UserEntity UserIbDb = userService.findByUsername(username);
        if(UserIbDb != null){
            UserIbDb.setUsername(user.getUsername());
            UserIbDb.setPassword(user.getPassword());
            userService.saveNewUser(UserIbDb);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);

    }
    @DeleteMapping("/deleteUser")
    public ResponseEntity<?> deleteUser(@RequestBody UserEntity user){
        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        userRepository.deleteByUsername(authentication.getName());
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);

    }

}
