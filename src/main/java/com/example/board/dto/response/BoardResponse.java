package com.example.board.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
@Schema(description = "게시글 응답 DTO")
public class BoardResponse {

    @Schema(description = "게시글 ID", example = "1")
    private Long id;

    @Schema(description = "제목", example = "첫 번째 게시글")
    private String title;

    @Schema(description = "내용", example = "게시판 CRUD + DTO 연습 내용")
    private String content;

    @Schema(description = "작성자", example = "지존")
    private String writer;

    @Schema(description = "등록일시", example = "2025-12-10T17:40:00")
    private LocalDateTime createdAt;

    @Schema(description = "수정일시", example = "2025-12-10T17:45:00")
    private LocalDateTime updatedAt;
}
