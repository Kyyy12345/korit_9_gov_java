package com.korit.study.ch12;

public class Comment {
    int id;
    String contents;
    Writer writer;
    Comment[] comments;

    Comment(int id, String contents, Writer writer, Comment[] comments) {
        this.id = id;
        this.contents = contents;
        this.writer = writer;
        this.comments = comments;
    }

    Comment(int id, String contents, Writer writer) {
        this.id = id;
        this.contents = contents;
        this.writer = writer;
    }
}
