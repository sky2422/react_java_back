package com.example.board.dto.request;

import lombok.Data;

@Data
public class BoardCreateRequest {
    private String title;
    private String content;
    private String writer;
}
