package com.example.anonbook.dto;

import java.time.LocalDateTime;

public class CommentDto {
    public Long id;
    public Long postId;
    public String content;
    public LocalDateTime creationTime;
}