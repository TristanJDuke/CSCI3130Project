package com.csci3130.trellobackend.Comment.service;

import com.csci3130.trellobackend.Comment.entity.CommentModel;
import com.csci3130.trellobackend.Comment.repository.CommentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CommentService implements ICommentService{

    @Autowired
    CommentRepository commentRepository;

    public String createComment(CommentModel commentModel){
        commentRepository.save(commentModel);
        return "Comment data successfully created";
    }
}
