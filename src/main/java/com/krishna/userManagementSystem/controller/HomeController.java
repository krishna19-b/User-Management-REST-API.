package com.krishna.userManagementSystem.controller;
import com.krishna.userManagementSystem.model.User;
import com.krishna.userManagementSystem.service.UserServiceImp;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class HomeController {
    UserServiceImp userServiceImp;
    HomeController(UserServiceImp userServiceImp){
        this.userServiceImp=userServiceImp;
    }

    @PostMapping("/users")
    public void addUser(@RequestBody User user) {

        userServiceImp.addUser(user);
    }

    @GetMapping("/users")
    public List<User> getUsers(){
        return userServiceImp.getUsers();
    }

    @PutMapping("/users/{id}")
    public User updateUser(@PathVariable int id, @RequestBody User user) {
        user.setId(id);

        return userServiceImp.updateUser(user);
    }

    @DeleteMapping("/users/{id}")
    public void deleteUser(@PathVariable int id) {
        userServiceImp.deleteUser(id);

    }

    @GetMapping("/users/{id}")
    public User getUser(@PathVariable int id) {
        return userServiceImp.getUser(id);
    }
}
