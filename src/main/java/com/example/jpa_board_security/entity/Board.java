package com.example.jpa_board_security.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "tbl_board2")
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Setter
public class Board extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long num;
    private String title;
    private String content;
    private Long hitcount;   //private Long hitcount
    private Long replyCnt;

    // USER
    @JoinColumn(name = "user_id")
    @ManyToOne
    private User user;
    // COMMENT
    @OneToMany(mappedBy = "board")
    private List<Comment> comments;

    @PrePersist
    public void prePersist() {
        this.hitcount = this.hitcount == null ? 0 : this.hitcount;
        this.replyCnt = this.replyCnt == null ? 0 : this.replyCnt;
    }
}
