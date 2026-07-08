package com.example.scheduledevelop.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@Entity
public class Schedule extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String username;   // 작성 유저명

    @Column(nullable = false)
    private String title;      // 할일 제목

    private String contents;   // 할일 내용

    public Schedule(String username, String title, String contents) {
        this.username = username;
        this.title = title;
        this.contents = contents;

    }
    public void update(String title, String contents) {
        this.title = title;
        this.contents = contents;
    }
}