package com.example.anonbook.service;

import com.example.anonbook.entity.Post;
import com.example.anonbook.repository.PostRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class PostService {

    private final PostRepository repository;

    public PostService(PostRepository repository) {
        this.repository = repository;
    }

    public List<Post> getAll() {
        return repository.findAll();
    }

    public Post getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Post create(String content, MultipartFile image) throws IOException {

        Post post = new Post();
        post.setContent(content);
        post.setCreationTime(LocalDateTime.now());

        if (image != null && !image.isEmpty()) {
            Files.createDirectories(Path.of("uploads"));
            String fileName = UUID.randomUUID() + "_" + image.getOriginalFilename();
            image.transferTo(Path.of("uploads", fileName));
            post.setImageName(fileName);
        }

        return repository.save(post);
    }
}