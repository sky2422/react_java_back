package com.example.board.controller;

import io.swagger.v3.oas.annotations.*;
import com.example.board.domain.Board;
import com.example.board.dto.request.BoardCreateRequest;
import com.example.board.dto.request.BoardUpdateRequest;
import com.example.board.dto.response.BoardResponse;
import com.example.board.service.BoardService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Tag(name = "Board API", description = "게시판 CRUD API")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/boards")
public class BoardController {

    private final BoardService boardService;

    private BoardResponse toResponse(Board board) {
        if(board == null) {
            return null;
        }
        return BoardResponse.builder()
                .id(board.getId())
                .title(board.getTitle())
                .content(board.getContent())
                .writer(board.getWriter())
                .createdAt(board.getCreatedAt())
                .updatedAt(board.getUpdatedAt())
                .build();
    }

    // 목록 조회
    @Operation(summary = "게시글 목록 조회", description = "등록된 모든 게시글 목록을 조회합니다.")
    @GetMapping
    public List<BoardResponse> list() {
        return boardService.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // 상세 조회
    @Operation(summary = "게시글 상세 조회", description = "ID로 특정 게시글의 상세 정보를 조회합니다.")
    @GetMapping("/{id}")
    public BoardResponse detail(
            @Parameter(description = "게시글 ID", example = "1")
            @PathVariable Long id) {

        Board board = boardService.findById(id);
        return toResponse(board);
    }

    // 등록
    @Operation(summary = "게시글 등록", description = "새로운 게시글을 등록합니다.")
    @PostMapping
    public BoardResponse create(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "게시글 등록 요청 DTO",
                    required = true
            )
            @RequestBody BoardCreateRequest request) {

        Board board = new Board();
        board.setTitle(request.getTitle());
        board.setContent(request.getContent());
        board.setWriter(request.getWriter());

        Board saved = boardService.insert(board);
        return toResponse(saved);
    }

    // 수정
    @Operation(summary = "게시글 수정", description = "기존 게시글을 수정합니다.")
    @PutMapping("/{id}")
    public BoardResponse update(
            @Parameter(description = "게시글 ID", example = "1")
            @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "게시글 수정 요청 DTO",
                    required = true
            )
            @RequestBody BoardUpdateRequest request) {

        Board board = new Board();
        board.setId(id);
        board.setTitle(request.getTitle());
        board.setContent(request.getContent());
        board.setWriter(request.getWriter());

        Board updated = boardService.update(board);
        return toResponse(updated);
    }

    // 삭제
    @Operation(summary = "게시글 삭제", description = "ID로 특정 게시글을 삭제합니다.")
    @DeleteMapping("/{id}")
    public String delete(
            @Parameter(description = "게시글 ID", example = "1")
            @PathVariable Long id) {

        boardService.delete(id);
        return "deleted";
    }
}
