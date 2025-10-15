package com.korit.study.ch12;

public class BoardMain {
    public static void main(String[] args) {
        // Board배열 - boards -> 게시글 2개(board 객체 2개)


        // Board - id(정수), title(문자열), content(문자열), writer(Writer), comments(Comment)

        // Writer - id(정수), name(문자열),


        //Comment - id(정수), contents(문자열), writer(Writer)

        //1. Board배열 2개의 공간 생성
        Board[] boards = new Board[2];


        //2. Writer 3명 생성
        Writer writer1 = new Writer(1, "에그몬");
        Writer writer2 = new Writer(2, "스팸몬");
        Writer writer3 = new Writer(3, "삼겹몬");

        /*Writer[] writers = new Writer[] {writer1, writer2, writer3};
        writers[0] = new Writer(1, "김준일");
        writers[1] = new Writer(2, "김준이");
        writers[2] = new Writer(3, "김준삼");*/

        //3. Comment - 4명 생성
        Comment comment1 = new Comment(1, "귀칼 무한성 또 보고싶다", writer1);
        Comment comment2 = new Comment(2, "체인쏘맨 재밌으려나", writer2);
        Comment comment3 = new Comment(3, "이직로그 꿀잼", writer3);
        Comment comment4 = new Comment(4, "생존수업 꿀잼", writer3);

        Comment[] comments = new Comment[]{comment1, comment2, comment3, comment4};

      /*  Comment[][] comments1 = new Comment[2][];
        comments[0] = new Comment[3];
        comments[1] = new Comment[3];
        comments1[0][0] = new Comment(1, "게시글1의 댓글1", writers[0]);
        comments1[0][1] = new Comment(2, "게시글1의 댓글2", writers[0]);
        comments1[0][2] = new Comment(3, "게시글1의 댓글3", writers[2]);
        comments1[1][0] = new Comment(4, "게시글2의 댓글1", writers[1]);
        comments1[1][1] = new Comment(5, "게시글2의 댓글2", writers[0]);
        comments1[1][2] = new Comment(6, "게시글2의 댓글3", writers[2]);*/

        //4. Board 2개 생성 -> 게시글 작성자와 댓글 작성자는 원하는 작성자를 주입한다.
        Board board1 = new Board(1, "코쿠시보", "개쌤", writer1, comments);
        /*Board board1 = new Board(1, "코쿠시보", "개쌤", writers[0], comments);*/
        Board board2 = new Board(2, "아카자", "순애남", writer3, comments);
        boards[0] = board1;
        boards[1] = board2;

        BoardPrintService boardPrintService = new BoardPrintService();
        boardPrintService.allPrintInfo(boards);

    }
}
