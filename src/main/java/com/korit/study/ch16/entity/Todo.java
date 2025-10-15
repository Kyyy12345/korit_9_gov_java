package com.korit.study.ch16.entity;

import java.time.LocalDateTime;

public class Todo {
    private int id;
    private String contents;
    private User user;
    private LocalDateTime createAt;

    public Todo(int id, String contents, User user, LocalDateTime createAt) {
        this.id = id;
        this.contents = contents;
        this.user = user;
        this.createAt = createAt;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    @Override
    public String toString() {
        return "Todo{" +
                "id=" + id +
                ", contents='" + contents + '\'' +
                ", user=" + user +
                ", createAt=" + createAt +
                '}';
    }
}
