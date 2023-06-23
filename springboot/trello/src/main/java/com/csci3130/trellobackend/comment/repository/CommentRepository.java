package com.csci3130.trellobackend.comment.repository;

import com.csci3130.trellobackend.comment.model.CommentModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<CommentModel, Long> {
}
