package com.example.service1.controller.user;

import com.example.service1.entity.User;
import com.example.service1.service.user.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    UserService userService = new UserService();

    @GetMapping(value = "/", produces = "text/html")
    public String welcomePage() throws Exception {
        return userService.welcomePage();
    }

    @GetMapping(value = "/users", produces = "application/json")
    public String getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping(value = "/user/{id}")
    public String getUserById(@PathVariable String id){
        return userService.getUserById(id);
    }

    @PostMapping(value = "/user")
    public String saveUser(@RequestBody User user){
        return userService.saveUser(user);
    }

    @PatchMapping(value = "/user/{id}")
    public String updateUser(@PathVariable String id, @RequestBody User user){
        return userService.updateUser(id,user);
    }

    @DeleteMapping(value = "/{id}")
    public String deleteUser(@PathVariable String id){
        return userService.deleteUser(id);
    }

}