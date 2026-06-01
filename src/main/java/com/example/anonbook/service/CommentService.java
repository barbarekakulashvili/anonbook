package com.example.anonbook.service;

import com.example.anonbook.entity.Comment;
import com.example.anonbook.repository.CommentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CommentService {

    private final CommentRepository repository;

    public CommentService(CommentRepository repository) {
        this.repository = repository;
    }

    public List<Comment> getByPostId(Long postId) {
        return repository.findByPostIdOrderByCreationTimeAsc(postId);
    }

    public void create(Long postId, String content) {
        Comment comment = new Comment();
        comment.setPostId(postId);
        comment.setContent(content);
        comment.setCreationTime(LocalDateTime.now());
        repository.save(comment);
    }
}