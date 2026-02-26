package com.practice.app.practice_app.controller;

import com.practice.app.practice_app.excphandler.UserNotFoundException;
import com.practice.app.practice_app.model.Users;
import com.practice.app.practice_app.services.UserDaoServies;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {

    @Autowired
    private UserDaoServies userDaoServies;


    @GetMapping("/user")
    public List<Users> fetchAllUser(){
        return userDaoServies.findAllUsers();
    }

    @GetMapping("/user/{id}")
    public Users fetchUserById(@PathVariable Integer id){
        Users user = userDaoServies.findUserById(id);
        if(user == null){
            throw new UserNotFoundException("id:"+ id );
        }
        return user;
    }

    @PostMapping("/adduser")
    public void addUser(@Valid @RequestBody Users user){
        userDaoServies.save(user);
    }

    @DeleteMapping("/deleteuser/{id}")
    public void deleteUserById(@PathVariable Integer id){
        userDaoServies.deleteUserById(id);

    }
}

