package com.example.jpa_board_security.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@EntityListeners(AuditingEntityListener.class)
@Getter
//@Entity
@MappedSuperclass //Super클래스로 지정하는 어노테이션
public class BaseEntity {
    @CreationTimestamp
    @Column(name="regdate", updatable = false)
    private LocalDateTime regDate;
    @LastModifiedDate
    @Column(name="updatedate", updatable = false)
    private LocalDateTime updateDate;
}
