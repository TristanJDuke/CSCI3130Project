package com.csci3130.trellobackend.user.controller;

import com.csci3130.trellobackend.user.model.UserModel;
import com.csci3130.trellobackend.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "*")
public class UserController {
    private final UserService userServiceImplementation;

    @Autowired
    public UserController(UserService userServiceImplementation) {
        this.userServiceImplementation = userServiceImplementation;
    }


    @CrossOrigin(origins = "*")
    @PostMapping("/save")
    public UserModel signupUser(@RequestBody UserModel userModel) throws Exception {
        return userServiceImplementation.signUpUser(userModel);
    }

    @GetMapping("/get_password/{email}")
    public String findPasswordByEmail(@PathVariable String email)
    {
        return userServiceImplementation.findPasswordByEmail(email);
    }

    @CrossOrigin(origins = "*")
    @GetMapping("/get_safequestion")
    public String findSafequestionByEmail(@PathVariable String email)
    {
        return userServiceImplementation.findSafequestionByEmail(email);
    }

//
//    @PostMapping("/setPassword")
//    public String
//
//    @GetMapping("/validate")
//    public String validate (@PathVariable String email, @PathVariable String anaswer){
//
//        user
//    }


    @PutMapping("/forgot")
    public boolean forgotPassword(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String answer = body.get("safequestion");
        String password = body.get("password");
        return  userServiceImplementation.forgotPassword(email,answer,password);
    }


    @GetMapping("/getAll")
    public List<UserModel> getAllUsers()
    {
        return userServiceImplementation.getAllUsers();
    }


    @CrossOrigin(origins = "*")
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserModel userModel) {
        // Get User's password and email.
        String email = userModel.getEmail();
        String password = userModel.getPassword();

        // Call the method of UserService for user authentication
        UserModel user = userServiceImplementation.authenticateUser(email, password);

        if (user == null) {
            // User authentication failed, return an error response
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid email or password");
        }

        // User authentication is successful, you can generate a token or set a session, etc.
        // Do proper authentication and authorization handling here

        // Return a successful response
        return ResponseEntity.ok("Login successful");
    }

}
