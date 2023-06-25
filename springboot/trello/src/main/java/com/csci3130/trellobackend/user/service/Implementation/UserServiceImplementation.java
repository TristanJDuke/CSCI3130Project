package com.csci3130.trellobackend.user.service.Implementation;

import com.csci3130.trellobackend.user.model.UserModel;
import com.csci3130.trellobackend.user.repository.UserRepository;
import com.csci3130.trellobackend.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImplementation implements UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserServiceImplementation(UserRepository userRepository) {
        this.userRepository = userRepository;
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

    @Override
    public String findPasswordByID(Long userID)
    {
        UserModel userModel = null;

        Optional<UserModel> optionalUserModel=  userRepository.findById(userID);
        if(optionalUserModel.isPresent())
        {
            userModel=optionalUserModel.get();
        }

        return userModel.getPassword();
    }

    @Override
    public String findSafequestionByID(Long userID)
    {
        UserModel userModel = null;

        Optional<UserModel> optionalUserModel=  userRepository.findById(userID);
        if(optionalUserModel.isPresent())
        {
            userModel=optionalUserModel.get();
        }

        return userModel.getSafequestion();
    }
}
