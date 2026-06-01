package com.example.anonbook.controller;

import com.example.anonbook.entity.Comment;
import com.example.anonbook.service.CommentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comment")
public class CommentController {

    private final CommentService service;

    public CommentController(CommentService service) {
        this.service = service;
    }

    @GetMapping("/{postId}")
    public List<Comment> get(@PathVariable Long postId) {
        return service.getByPostId(postId);
    }

    @PostMapping
    public void create(@RequestParam Long postId, @RequestParam String content) {
        service.create(postId, content);
    }
}