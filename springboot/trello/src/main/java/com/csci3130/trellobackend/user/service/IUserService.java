package com.csci3130.trellobackend.user.service;

import com.csci3130.trellobackend.task.model.TaskModel;
import com.csci3130.trellobackend.user.entiry.UserModel;

import java.util.List;

public interface IUserService {
     UserModel signUpUser(UserModel userModel) throws Exception;
     List<UserModel> getAllUsers();
}
