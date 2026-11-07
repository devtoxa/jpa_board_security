package com.example.jpa_board_security.dto;

import com.example.jpa_board_security.entity.Board;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor // 기본 생성자 추가 (Jackson 역직렬화에 필수)
@AllArgsConstructor // 모든 필드 생성자 추가
public class BoardRequestDTO {
    private Long num;
    private String title;
    private String username;
    private Long hitcount;
    private LocalDateTime regdate;
    private LocalDateTime updatedate;
    private String content;

}
