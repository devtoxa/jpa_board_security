package com.example.jpa_board_security.repository;

import com.example.jpa_board_security.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment,Long> {
    @Query("select sc from Comment sc where sc.board.num=?1")
    List<Comment> findByBnum(long num);
//    List<Comment> findByBoard_Num(long num);
    void deleteByCnum(long cnum);
    Comment findByCnum(long cnum);
}
