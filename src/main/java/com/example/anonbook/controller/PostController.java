package com.example.anonbook.controller;

import com.example.anonbook.entity.Post;
import com.example.anonbook.service.PostService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/post")
public class PostController {

    private final PostService service;

    public PostController(PostService service) {
        this.service = service;
    }

    @GetMapping
    public List<Post> all() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Post one(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Post create(@RequestParam String content, @RequestParam(required = false) MultipartFile image) throws IOException {
        return service.create(content, image);
    }
}