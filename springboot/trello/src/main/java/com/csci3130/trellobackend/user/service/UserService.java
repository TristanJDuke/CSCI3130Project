package com.csci3130.trellobackend.user.service;

import com.csci3130.trellobackend.user.model.UserModel;

import java.util.List;

public interface UserService {
     UserModel signUpUser(UserModel userModel) throws Exception;
     List<UserModel> getAllUsers();

     String findPasswordByID(Long userID);

     String findSafequestionByID(Long userID);
}
