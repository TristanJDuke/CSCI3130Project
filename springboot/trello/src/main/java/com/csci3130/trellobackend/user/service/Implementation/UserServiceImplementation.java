package com.csci3130.trellobackend.user.service.Implementation;

import com.csci3130.trellobackend.task.service.TaskService;
import com.csci3130.trellobackend.user.model.UserModel;
import com.csci3130.trellobackend.user.repository.UserRepository;
import com.csci3130.trellobackend.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImplementation implements UserService {

    private final UserRepository userRepository;

    private final TaskService taskServiceImpl;

    @Autowired
    public UserServiceImplementation(UserRepository userRepository, TaskService taskServiceImpl) {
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
