package com.csci3130.trellobackend.Comment.service;

import com.csci3130.trellobackend.Comment.entity.CommentModel;

public interface ICommentService {

    String createComment(CommentModel commentModel);
}
