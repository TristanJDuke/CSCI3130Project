package com.csci3130.trellobackend.comment.controller;

import com.csci3130.trellobackend.comment.model.CommentModel;
import com.csci3130.trellobackend.comment.service.Implementation.CommentServiceImplementation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("comment")
public class CommentController {

    @Autowired
    CommentServiceImplementation commentService;

    @PostMapping("/save")
    public String createComment(@RequestBody CommentModel commentModel){
        String response = commentService.createComment(commentModel);
        return response;
    }
}
