package com.example.jpa_board_security.service;

import com.example.jpa_board_security.config.auth.PrincipalUser;
import com.example.jpa_board_security.dto.BoardDTO;
import com.example.jpa_board_security.dto.BoardRequestDTO;
import com.example.jpa_board_security.dto.BoardResponseDTO;
import com.example.jpa_board_security.entity.Board;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface BoardService {
    void insert(BoardDTO boardDTO, PrincipalUser principalUser);
    void delete(long num);
    List<BoardResponseDTO> findAll();
    long count(String field, String word) ;
    Page<Board> findAll(String field, String word, Pageable pageable);
    long getCount();

    BoardResponseDTO findByNum(Long num);

    void update(BoardRequestDTO boardRequestDTO);

}
