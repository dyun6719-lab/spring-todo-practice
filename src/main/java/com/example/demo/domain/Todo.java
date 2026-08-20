package com.example.demo.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Todo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String content;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TodoStatus status;

    private LocalDateTime createdAt;

    @Builder
    public Todo(String title, String content) {
        this.title = title;
        this.content = content;
        this.status = TodoStatus.READY;
        this.createdAt = LocalDateTime.now();
    }

    public void update(String title, String content, TodoStatus status) {
        this.title = title;
        this.content = content;
        this.status = status;
    }
}