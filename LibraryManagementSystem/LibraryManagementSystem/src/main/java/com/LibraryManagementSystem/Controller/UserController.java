package com.LibraryManagementSystem.Controller;

import com.LibraryManagementSystem.Entity.User;
import com.LibraryManagementSystem.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("user")
public class UserController {

    @Autowired
    UserService userService;

    //Get All Users
    @GetMapping("getAll")
    public List<User> getAllUsers(){
        return userService.getAllUsers();
    }

    //Add User
    @PostMapping("add")
    public User addUser(@RequestBody User user){
        return userService.save(user);
    }

    //Update User
    @PutMapping("/update/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user){
        return userService.updateUser(id, user);
    }

    //Delete User
    @DeleteMapping("/delete/{id}")
    public void deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
    }
}
