package com.csci3130.trellobackend.Comment.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class CommentModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Comment_ID;

    private String Content;


    public CommentModel(Long comment_ID, String content) {
        Comment_ID = comment_ID;
        Content = content;
    }

    public CommentModel() {
    }

    public Long getComment_ID() {
        return Comment_ID;
    }

    public void setComment_ID(Long comment_ID) {
        Comment_ID = comment_ID;
    }

    public String getContent() {
        return Content;
    }

    public void setContent(String content) {
        Content = content;
    }
}
