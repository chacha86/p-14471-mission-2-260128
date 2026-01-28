package com.ll.wiseSaying.wiseSaying;

import java.util.*;

public class App {
    private final Scanner sc = new Scanner(System.in);
    private int idCnt = 0;
    private final List<WiseSaying> wiseSayings = new ArrayList<>();

    public void run() {

        System.out.println("== 명언 앱 ==");

        while (true) {
            System.out.print("명령) ");
            String cmd = sc.nextLine().trim();

            String action = cmd.split("\\?")[0];

            switch (action) {
                case "종료" -> {
                    return;
                }
                case "등록"-> actionWrite();
                case "목록"-> actionList();
                case "삭제"-> actionDelete(cmd);
                case "수정"-> actionModify(cmd);
                default->{}

            }
        }
    }

    private void actionModify(String cmd) {

        int id = Integer.parseInt(cmd.split("=")[1]);

        WiseSaying find = null;
        find = findById(id);

        if(find!=null){
            System.out.println("작가(기존) : " + find.getAuthor());
            System.out.print("작가 : ");
            String author = sc.nextLine().trim();

            System.out.println("명언(기존) : " + find.getContent());
            System.out.print("명언 : ");
            String content = sc.nextLine().trim();

            find.setAuthor(author);
            find.setContent(content);
        }else{
            System.out.printf("%d번 명언은 존재하지 않습니다.\n",id);
        }

    }

    private void actionDelete(String cmd) {

        int id = Integer.parseInt(cmd.split("=")[1]);

        WiseSaying find = null;
        find = findById(id);

        if(find!=null){
            wiseSayings.remove(find);
            System.out.printf("%d번 명언이 삭제되었습니다. \n",id);
        }else{
            System.out.printf("%d번 명언은 존재하지 않습니다.\n",id);
        }

    }

    private void actionList() {

        System.out.println("번호 / 작가 / 명언");
        System.out.println("-------------------");

        for (int i=wiseSayings.size()-1; i>=0; i--) {
            WiseSaying ws = wiseSayings.get(i);
            System.out.printf("%d / %s / %s\n", ws.id, ws.author, ws.content);
        };
    }

    private void actionWrite() {

        System.out.print("명언: ");
        String content = sc.nextLine().trim();
        System.out.print("작가: ");
        String author = sc.nextLine().trim();

        idCnt++;
        WiseSaying wiseSaying = new WiseSaying(idCnt, author, content);

        wiseSayings.add(wiseSaying);

        System.out.printf("%d번 명언이 등록되었습니다.\n", wiseSaying.getId());

    }


    private WiseSaying findById(int id) {
        for (WiseSaying ws : wiseSayings) {
            if(ws.getId() == id){
                return ws;
            }
        }
        return null;
    }

}
