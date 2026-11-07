package com.example.jpa_board_security.service;

import com.example.jpa_board_security.entity.Board;
import com.example.jpa_board_security.entity.Comment;
import com.example.jpa_board_security.repository.BoardRepository;
import com.example.jpa_board_security.repository.CommentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements  CommentService {
    private final CommentRepository commentRepository;
    private final BoardRepository boardRepository;
    //댓글 삭제

    //댓글 추가
    @Transactional
    public void save(Comment comment) {
        commentRepository.save(comment);
        // 댓글 추가가 되면 jpa_board 의 replyCnt 값을 1증가 해야 됨
        //Board를 가져와서 그 replyCnt 1증가
        Board b = boardRepository.findByNum(comment.getBoard().getNum());
        b.setReplyCnt(b.getReplyCnt() + 1);

    }

    //댓글전체보기
    public List<Comment> findByAll(long bnum) {
        return  commentRepository.findByBnum(bnum);
//        return commentRepository.findByBoard_Num(bnum);
    }

    //댓글개수
    public long count(long num) {
        //Board의 replyCnt 를 리턴
        return boardRepository.findById(num).get().getReplyCnt();
    }

    @Transactional
    public Comment deleteByCnum(long cnum) {
        Comment c = commentRepository.findByCnum(cnum);
        Board b = boardRepository.findByNum(c.getBoard().getNum());
        commentRepository.deleteByCnum(cnum);
        return c;
    }
}