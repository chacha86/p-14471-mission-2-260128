package com.back;

import java.util.Scanner;

public class App {

    Scanner sc = new Scanner(System.in);
    int lastId = 0;
    WiseSaying[] wiseSayings = new WiseSaying[10];
    int lastWiseSayingID = -1;

    public void run() {

        System.out.println("== 명언 앱 ==");

        while(true) {
            System.out.print("명령) ");
            String cmd = sc.nextLine();

            if (cmd.equals("종료")) break;

            if (cmd.equals("등록")) {
                actionWrite();
            } else if (cmd.equals("목록")) {
                actionList();
            } else if (cmd.startsWith("삭제")) {
                actionDelete(cmd);
            } else if (cmd.startsWith("수정")) {
                actionModify(cmd);
            }
        }
    }

    private void actionModify(String cmd) {
        String idStr = cmd.split("=")[1];
        int id = Integer.parseInt(idStr);
        WiseSaying wiseSaying = findById(id);

        if (wiseSaying == null) {
            System.out.println(id + "번 명언은 존재하지 않습니다.");
            return;
        }

        System.out.print("명언(기존) : %s\n".formatted(wiseSaying.content));
        System.out.print("명언 : ");
        String content = sc.nextLine();
        System.out.print("작가(기존) : %s\n".formatted(wiseSaying.author));
        System.out.print("작가 : ");
        String author = sc.nextLine();

        modify(wiseSaying, content, author);
    }

    private void modify(WiseSaying wiseSaying, String content, String author) {
        wiseSaying.author = author;
        wiseSaying.content = content;
    }

    private WiseSaying findById(int modifyTarget) {;

        for (int i=0; i<=lastWiseSayingID; i++) {
            if (wiseSayings[i].id == modifyTarget) {
                return wiseSayings[i];
            }
        }
        return null;
    }

    private void actionDelete(String cmd) {

        String idStr = cmd.split("=")[1];
        int id = Integer.parseInt(idStr);

        boolean rst = delete(id);
        if (rst) {
            System.out.println(id + "번 명언이 삭제되었습니다.");
        } else {
            System.out.println(id + "번 명언은 존재하지 않습니다.");
        }

    }

    private boolean delete(int deleteTarget) {
        int foundIndex = -1;

        for (int i=0; i<=lastWiseSayingID; i++) {
            if (wiseSayings[i].id == deleteTarget) {
                foundIndex = i;
            }
        }

        if (foundIndex == -1) return false;

        for (int i=foundIndex; i<lastWiseSayingID; i++) {
            wiseSayings[i] = wiseSayings[i+1];
        }

        lastWiseSayingID--;

        return true;
    }

    private void actionList() {
        System.out.println("번호 / 작가 / 명언");
        System.out.println("--------------------------");

        WiseSaying[] foundedWiseSayings = findList();
        for (WiseSaying wiseSaying : foundedWiseSayings) {
            System.out.println(wiseSaying.id + " / " + wiseSaying.author + " / " + wiseSaying.content);
        }

        for (int i = lastWiseSayingID; i >= 0; i--) {

        }
    }

    private WiseSaying[] findList() {
        WiseSaying[] foundedWiseSayings = new WiseSaying[lastWiseSayingID+1];
        int foundedWiseSayingIndex = -1;

        for (int i= lastWiseSayingID; i>=0; i--) {
             foundedWiseSayings[++foundedWiseSayingIndex] = wiseSayings[i];
        }

        return foundedWiseSayings;
    }

    private void actionWrite() {
        System.out.print("명언 : ");
        String content = sc.nextLine();
        System.out.print("작가 : ");
        String author = sc.nextLine();

        WiseSaying wiseSaying = write(content, author);

        System.out.println(wiseSaying.id + "번 명언이 등록되었습니다.");
    }

    private WiseSaying write(String content, String author) {
        WiseSaying wiseSaying = new WiseSaying();   // 매번 새로운 객체 생성해서 집어 넣어야함
        wiseSaying.id = ++lastId;
        wiseSaying.author = author;
        wiseSaying.content = content;

        wiseSayings[++lastWiseSayingID] = wiseSaying;

        return wiseSaying;
    }
}
