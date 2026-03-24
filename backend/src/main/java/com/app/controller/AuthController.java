package com.app.controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.app.repository.UserRepository;
import com.app.model.User;

@RestController
@RequestMapping("/auth")
@CrossOrigin
public class AuthController {

 @Autowired
 private UserRepository repo;

 @PostMapping("/register")
 public User register(@RequestBody User user){
   return repo.save(user);
 }

 @PostMapping("/login")
 public String login(@RequestBody User user){
   return repo.findByUsername(user.getUsername())
     .map(u -> u.getPassword().equals(user.getPassword()) ? u.getRole() : "INVALID")
     .orElse("NOT_FOUND");
 }
}
