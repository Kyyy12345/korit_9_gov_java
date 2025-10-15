package com.korit.study.ch14;

import java.time.LocalDateTime;

public class Todo {
    int id;
    String contents;
    User user;
    LocalDateTime createAt;

    public Todo(int id, String contents, User user, LocalDateTime createAt) {
        this.id = id;
        this.contents = contents;
        this.user = user;
        this.createAt = createAt;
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
