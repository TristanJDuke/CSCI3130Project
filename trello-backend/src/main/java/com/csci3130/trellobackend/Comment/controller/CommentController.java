package com.csci3130.trellobackend.Comment.controller;

import com.csci3130.trellobackend.Comment.entity.CommentModel;
import com.csci3130.trellobackend.Comment.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("comment")
public class CommentController {

    @Autowired
    CommentService commentService;

    @PostMapping("/save")
    public String createComment(@RequestBody CommentModel commentModel){
        String response = commentService.createComment(commentModel);
        return response;
    }
}
