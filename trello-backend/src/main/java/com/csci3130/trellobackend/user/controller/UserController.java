package com.csci3130.trellobackend.user.controller;

import com.csci3130.trellobackend.user.entiry.UserModel;
import com.csci3130.trellobackend.user.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    private final IUserService userServiceImpl;

    @Autowired
    public UserController(IUserService userServiceImpl) {
        this.userServiceImpl = userServiceImpl;
    }

    @PostMapping("/save")
    public UserModel signupUser(@RequestBody UserModel userModel) throws Exception {
        return userServiceImpl.signUpUser(userModel);
    }

    // update
    // GetPassword
}
