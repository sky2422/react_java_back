package com.example.board.service;

import com.example.board.domain.Board;
import com.example.board.mapper.BoardMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BoardService {

    private final BoardMapper boardMapper;

    public List<Board> findAll() {
        return boardMapper.findAll();
    }

    public Board findById(Long id) {
        return boardMapper.findById(id);
    }

    public Board insert(Board board) {
        boardMapper.insert(board);   // useGeneratedKeys 로 id 세팅됨
        return boardMapper.findById(board.getId());
    }

    public Board update(Board board) {
        boardMapper.update(board);
        return boardMapper.findById(board.getId());
    }

    public void delete(Long id) {
        boardMapper.delete(id);
    }
}
