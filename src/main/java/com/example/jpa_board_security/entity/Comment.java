package com.example.jpa_board_security.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table( name = "tbl_comment2")
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Setter
public class Comment extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cnum;
    private String content;

    // User
    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;
    // Board
    @ManyToOne
    @JoinColumn(name = "bnum")
    private Board board;
}
