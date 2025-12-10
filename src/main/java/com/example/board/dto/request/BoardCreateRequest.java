package com.example.board.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "게시글 등록 요청 DTO")
public class BoardCreateRequest {
    @Schema(description = "제목", example = "첫 번째 게시글")
    private String title;

    @Schema(description = "내용", example = "게시판 CRUD + DTO 연습")
    private String content;

    @Schema(description = "작성자", example = "지존")
    private String writer;
}
