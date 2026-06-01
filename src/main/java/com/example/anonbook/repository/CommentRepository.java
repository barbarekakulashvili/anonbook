package com.example.anonbook.repository;

import com.example.anonbook.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByPostIdOrderByCreationTimeAsc(Long postId);
}