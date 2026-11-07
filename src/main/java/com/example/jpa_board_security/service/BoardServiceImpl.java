package com.example.jpa_board_security.service;

import com.example.jpa_board_security.config.auth.PrincipalUser;
import com.example.jpa_board_security.dto.BoardDTO;
import com.example.jpa_board_security.dto.BoardRequestDTO;
import com.example.jpa_board_security.dto.BoardResponseDTO;
import com.example.jpa_board_security.entity.Board;
import com.example.jpa_board_security.repository.BoardRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BoardServiceImpl implements BoardService {
    private final BoardRepository boardRepository;

    @Override
    public void insert(BoardDTO boardDTO, PrincipalUser principalUser) {
        Board board = Board.builder().title(boardDTO.getTitle()).content(boardDTO.getContent())
                .user(principalUser.getUser()).build();
        boardRepository.save(board);
    }

    @Override
    public void delete(long num) {
        boardRepository.deleteById(num);
    }

    @Override
    public List<BoardResponseDTO> findAll() {
        List<Board> lists = boardRepository.findAll();
        List<BoardResponseDTO> boards = lists.stream().map(BoardResponseDTO::new).toList();
        return boards;
    }

    @Override
    public long count(String field, String word) {
        long count =  boardRepository.count(); //검색 아님
        if(field.equals("title")){
            count = boardRepository.cntTitleSearch(word);
        }else if(field.equals("content")){
            count = boardRepository.cntContentSearch(word);
        }
        return  count;
    }

    @Override
    public Page<Board> findAll(String field, String word, Pageable pageable) {
        Page<Board> boards = boardRepository.findAll(pageable);
        if(field.equals("title")){
            boards = boardRepository.findByTitleContaining(word, pageable);
        }else if(field.equals("content")){
            boards = boardRepository.findByContentContaining(word, pageable);
        }
        return  boards;
    }

    @Override
    public long getCount() {
        return boardRepository.count();
    }

    @Override
    public BoardResponseDTO findByNum(Long num) {
        Board b = boardRepository.findByNum(num);
        BoardResponseDTO boardResponseDTO = new BoardResponseDTO(b);
        return boardResponseDTO;
    }

    @Override
    @Transactional
    public void update(BoardRequestDTO boardRequestDTO) {
        Board b = boardRepository.findById(boardRequestDTO.getNum()).get();
        b.setTitle(boardRequestDTO.getTitle());
        b.setContent(boardRequestDTO.getContent());

    }


}
