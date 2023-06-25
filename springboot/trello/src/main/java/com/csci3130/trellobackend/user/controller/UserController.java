package com.csci3130.trellobackend.user.controller;

import com.csci3130.trellobackend.user.model.UserModel;
import com.csci3130.trellobackend.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userServiceImplementation;

    @Autowired
    public UserController(UserService userServiceImplementation) {
        this.userServiceImplementation = userServiceImplementation;
    }

    @PostMapping("/save")
    public UserModel signupUser(@RequestBody UserModel userModel) throws Exception {
        return userServiceImplementation.signUpUser(userModel);
    }

    @GetMapping("/get_password/{userID}")
    public String findPasswordByID(@PathVariable Long userID)
    {
        return userServiceImplementation.findPasswordByID(userID);
    }

    @GetMapping("/get_safequestion/{userID}")
    public String findSafequestionByID(@PathVariable Long userID)
    {
        return userServiceImplementation.findSafequestionByID(userID);
    }

    @GetMapping("/getAll")
    public List<UserModel> getAllUsers()
    {
        return userServiceImplementation.getAllUsers();
    }


}


    // update
//    @PutMapping("/{id}")
//    public UserModel updateUser(@PathVariable long user_ID, @RequestBody UserModel updatedUser) {
//        UserModel user = findUserById(user_ID);
//    }

    // GetPassword
