package com.example.board.controller;

import com.example.board.domain.Board;
import com.example.board.dto.request.BoardCreateRequest;
import com.example.board.dto.request.BoardUpdateRequest;
import com.example.board.dto.response.BoardResponse;
import com.example.board.service.BoardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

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
    @GetMapping
    public List<BoardResponse> list() {
        return boardService.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // 상세 조회
    @GetMapping("/{id}")
    public BoardResponse detail(@PathVariable Long id) {
        Board board = boardService.findById(id);
        return toResponse(board);
    }

    // 등록
    @PostMapping
    public BoardResponse create(@RequestBody BoardCreateRequest request) {
        Board board = new Board();
        board.setTitle(request.getTitle());
        board.setContent(request.getContent());
        board.setWriter(request.getWriter());

        Board saved = boardService.insert(board);
        return toResponse(saved);
    }

    // 수정
    @PutMapping("/{id}")
    public BoardResponse update(@PathVariable Long id,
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
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        boardService.delete(id);
        return "deleted";
    }
}
