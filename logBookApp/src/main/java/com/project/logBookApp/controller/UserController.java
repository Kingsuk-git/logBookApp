package com.project.logBookApp.controller;

import com.project.logBookApp.entity.User;
import com.project.logBookApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public List<User> getAllUsers(){
        return userService.getAllUser();
    }

    @PostMapping
    public void createUser(@RequestBody User user){
        userService.save(user);
    }

    @PutMapping("/{userName")
    public ResponseEntity<?> updateUser(@RequestBody User user, @PathVariable String userName){
        User userToUpdate = userService.findByUsername(userName);

        if(userToUpdate!=null){
            userToUpdate.setUserName(user.getUserName());
            userToUpdate.setPassword(user.getPassword());
            userService.save(userToUpdate);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
