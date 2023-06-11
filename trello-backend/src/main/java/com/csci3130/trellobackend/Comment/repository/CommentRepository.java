package com.csci3130.trellobackend.Comment.repository;

import com.csci3130.trellobackend.Comment.entity.CommentModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<CommentModel, Long> {

    CommentModel findByComment_ID(Long Comment_ID);
}
