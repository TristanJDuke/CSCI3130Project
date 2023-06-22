package com.csci3130.trellobackend.user.service;

import com.csci3130.trellobackend.task.service.ITaskService;
import com.csci3130.trellobackend.user.entiry.UserModel;
import com.csci3130.trellobackend.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements IUserService {

    private final UserRepository userRepository;

    private final ITaskService taskServiceImpl;

    @Autowired
    public UserServiceImpl(UserRepository userRepository, ITaskService taskServiceImpl) {
        this.userRepository=userRepository;
        this.taskServiceImpl = taskServiceImpl;
    }

    @Override
    public UserModel signUpUser(UserModel userModel) throws Exception {
        return userRepository.save(userModel);
    }


    @Override
    public List<UserModel> getAllUsers()
    {
        return userRepository.findAll();
    }
}
