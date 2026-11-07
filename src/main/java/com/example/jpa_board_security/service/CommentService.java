package com.example.jpa_board_security.service;

import com.example.jpa_board_security.entity.Board;
import com.example.jpa_board_security.entity.Comment;
import com.example.jpa_board_security.repository.BoardRepository;
import com.example.jpa_board_security.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

public interface CommentService {

    void save(Comment comment);

    //댓글전체보기
    List<Comment> findByAll(long bnum);

    //댓글개수
    long count(long num);

    Comment deleteByCnum(long cnum);

}
