package com.example.board.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "게시글 수정 요청 DTO")
public class BoardUpdateRequest {

    @Schema(description = "제목", example = "수정된 제목")
    private String title;

    @Schema(description = "내용", example = "수정된 내용")
    private String content;

    @Schema(description = "작성자", example = "지존")
    private String writer;
}
