package com.example.jpa_board_security.dto;

import com.example.jpa_board_security.entity.Board;
import lombok.*;

import java.time.LocalDateTime;

@Getter
public class BoardResponseDTO {
    private Long num;
    private  String title;
    private  String username;
    private Long hitcount;
    private LocalDateTime regdate;
    private LocalDateTime updatedate;
    private String content;
    public BoardResponseDTO(Board board) {
        this.content = board.getContent();
        this.num=board.getNum();
        this.title=board.getTitle();
        this.username = board.getUser().getUsername();
        this.hitcount=board.getHitcount();
        this.regdate=board.getRegDate();
        this.updatedate=board.getUpdateDate();
    }

}
