package com.csci3130.trellobackend.user.service.Implementation;

import com.csci3130.trellobackend.user.model.UserModel;
import com.csci3130.trellobackend.user.repository.UserRepository;
import com.csci3130.trellobackend.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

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
    public String findPasswordByEmail(String email)
    {
        UserModel userModel;

        userModel= userRepository.findByEmail(email);
        if(userModel == null)
        {
            return null;
        }

        return userModel.getPassword();
    }

    @Override
    public String findSafequestionByEmail(String email)
    {
        UserModel userModel = null;

        userModel=  userRepository.findByEmail(email);
        if(userModel == null)
        {
            return null;
        }

        return userModel.getSafequestion();
    }



    public UserModel authenticateUser(String email, String password) {
        // Find users by email
        UserModel user = userRepository.findByEmail(email);

        if (user == null) {
            // If user is not exist, return null;
            return null;
        }

        // Password verification using a password encryption tool such as BCrypt


        if (!password.equals(user.getPassword())) {
            // If password is not match, then return null;
            return null;
        }

        // If the password verification is successful, return the user object
        return user;
    }


    public boolean forgotPassword(String email, String answer, String newPass) {

        UserModel user = userRepository.findByEmail(email);
        if (user.getSafequestion().equals(answer)) {
            user.setPassword(newPass);
            userRepository.save(user);
            return true;
        } else {
            return false;
        }
    }
}
