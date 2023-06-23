package com.csci3130.trellobackend.comment.service.Implementation;

import com.csci3130.trellobackend.comment.model.CommentModel;
import com.csci3130.trellobackend.comment.repository.CommentRepository;
import com.csci3130.trellobackend.comment.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CommentServiceImplementation implements CommentService {

    @Autowired
    CommentRepository commentRepository;

    @Override
    public String createComment(CommentModel commentModel){
        commentRepository.save(commentModel);
        return "Comment data successfully created";
    }
}
