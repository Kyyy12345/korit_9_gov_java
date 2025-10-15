package com.korit.study.ch12;

import java.util.Scanner;

public class BoardPrintService {
    Scanner scanner = new Scanner(System.in);
    void allPrintInfo(Board[] boards) {
        System.out.println("[게시판 정보]");
        for (int i = 0; i < boards.length; i++) {
            System.out.println("게시판 번호: " + boards[i].id);
            System.out.println("게시판 제목: " + boards[i].title);
            System.out.println("게시판 내용: " + boards[i].contents);
            System.out.println();
        }


        for (int i = 0; i < boards.length; i++) {
            printWriterInfo(boards[i].writer);
            System.out.println();
        }

        for (int i = 0; i < boards.length; i++) {
            printCommentsInfo(boards[i].comments);
            System.out.println();
        }

        /*for (int i = 0; i < boards.length; i++) {
            Board board = boards[i];
            System.out.println("게시글 번호: " + board.id);
            System.out.println("게시글 제목: " + board.title);
            System.out.println("게시글 내용: " + board.contents);
            System.out.println("게시글 작성자 ID: " + board.writer.id);
            System.out.println("게시글 작성자 이름: " + board.writer.name);
            for (int j = 0; j < board.comments.length; j++) {
                Comment comment = board.comments[j];
                System.out.println("댓글 ID: " + comment.id);
                System.out.println("댓글 내용: " + comment.contents);
                System.out.println("댓글 작성자 ID: " + comment.writer.id);
                System.out.println("댓글 작성자 이름: " + comment.writer.name);
            }
            System.out.println();

            for (Comment comment : board.comments) {
                System.out.println("댓글 ID: " + comment.id);
                System.out.println("댓글 내용: " + comment.contents);
                System.out.println("댓글 작성자 ID: " + comment.writer.id);
                System.out.println("댓글 작성자 이름: " + comment.writer.name);
            }
            System.out.println();

        }*/


    }

    void printWriterInfo(Writer writer) {
        System.out.println("[작성자 정보]");
        System.out.println("작성자 ID: " + writer.id);
        System.out.println("작성자 나이: " + writer.name);
    }

    void printCommentsInfo(Comment[] comments) {
        System.out.println("[댓글 정보]");
        for (int i = 0; i < comments.length; i++) {
            System.out.println("댓글 ID: " + comments[i].id);
            System.out.println("댓글내용: " + comments[i].contents);
            System.out.println("댓글 작성자: " + comments[i].writer.name);
            System.out.println("댓글 작성자 ID: " + comments[i].writer.id);
            System.out.println();
        }

    }


}
