package com.csci3130.trellobackend.user.model;

public record UserModelObject(Long userID, String firstName, String lastName, String email, String password,
                              String safequestion) {
}