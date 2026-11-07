package com.example.jpa_board_security.repository;

import com.example.jpa_board_security.entity.Board;
import com.example.jpa_board_security.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface BoardRepository
        extends JpaRepository<Board,Long > {
    Board findByNum(Long num);//Query Method : method 이름을 규칙에 맞게 작성하면 sql 문 생성
    Page<Board> findByTitleContaining(String word, Pageable pageable);
    Page<Board> findByContentContaining(String word, Pageable pageable);
    @Query(value = "select count(*) from tbl_board2  where title like concat('%', :word,'%')", nativeQuery = true)
    public  long cntTitleSearch(@Param("word") String word);
    @Query(value = "select count(*) from tbl_board2 where content like concat('%',:word,'%')", nativeQuery = true)
    public  long cntContentSearch(@Param("word") String word);
}

