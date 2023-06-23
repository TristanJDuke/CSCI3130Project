package com.csci3130.trellobackend.comment.service;

import com.csci3130.trellobackend.comment.model.CommentModel;

public interface CommentService {

    String createComment(CommentModel commentModel);
}
