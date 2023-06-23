package com.csci3130.trellobackend.user.repository;

import com.csci3130.trellobackend.user.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserModel, Long> {

    UserModel findByuserID(Long userID);

    UserModel findByemail(String email);



}
