package com.example.CRUD.controller;

import com.example.CRUD.exception.UserNotFoundException;
import com.example.CRUD.modal.User;
import com.example.CRUD.service.IUserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/user")
@RestController
public class UserController {

    private final IUserService userService;

   public UserController(IUserService userService){
       this.userService = userService;
   }

    @PostMapping("/add")
    public User createUser(@RequestBody User user){
        return userService.createUser(user);
    }

    @GetMapping("/id/{userId}")
    public ResponseEntity<User> getSingleUser(@PathVariable Long userId){
        return ResponseEntity.ok(userService.getSingleUser(userId));
    }

    @GetMapping("/")
    public List<User> getAllUser(){
        return userService.getAllUser();
    }

    @GetMapping("/name")
    public ResponseEntity<User> getUserByName(@RequestParam String name) {
        return ResponseEntity.ok(userService.getUserByName(name));
    }

    @PutMapping("/update/{userId}")
    public ResponseEntity<User> updateUserById(@RequestBody User user, @PathVariable Long userId) {
        return ResponseEntity.ok(userService.updateUserById(user, userId));
    }

    @DeleteMapping("/delete/{userId}")
    public void deleteById(@PathVariable Long userId){
        userService.deleteById(userId);
    }
}
