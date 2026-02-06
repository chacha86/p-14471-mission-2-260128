package com.org.wisesaying.controller;

import com.org.system.controller.SystemController;
import com.org.global.Rq;
import com.org.wisesaying.entity.WiseSaying;
import com.org.wisesaying.repository.WiseSayingRepository;
import com.org.wisesaying.service.WiseSayingService;

import java.util.Scanner;

public class WiseSayingController {

    private final Scanner sc = new Scanner(System.in);
    private final WiseSayingRepository wiseSayingRepository = new WiseSayingRepository();
    private final SystemController systemController = new SystemController();
    private final WiseSayingService wiseSayingService = new WiseSayingService();

    //============ 등록 ============//
    public void actionWrite() {
        System.out.print("명언: ");
        String content = sc.nextLine();

        System.out.print("작가: ");
        String author = sc.nextLine();

        WiseSaying wiseSaying = wiseSayingRepository.save(content, author);
        System.out.println(wiseSaying.getId() + "번 명언이 등록되었습니다.");
    }

    //============ 목록 ============//
    public void actionList() {
        System.out.println("번호 / 작가 / 명언");
        System.out.println("---------------------");

        printList();
    }

    // 목록 출력(역순)
    private void printList() {
        WiseSaying[] wiseSayings = wiseSayingRepository.findAll();
        for (int i = wiseSayings.length - 1; i >= 0; i--) {
            WiseSaying ws = wiseSayings[i];
            System.out.println(ws.getId() + " / " + ws.getAuthor() + " / " + ws.getContent());
        }
    }

    //============ 삭제 ============//
    public void actionDelete() {
        System.out.print("삭제할 명언 번호: ");
        String input = sc.nextLine().trim();

        int id = parseIdFromInput(input);
        if (id == -1) {
            return;
        }

        deleteById(id);
    }

    //============ 삭제 (명령어 형식) ============//
    public void actionDeleteById(Rq rq) {
        int id = rq.getIntParam("id", -1);
        if (id == -1) {
            System.out.println("올바른 형식이 아닙니다. (예: 삭제?id=1)");
            return;
        }

        deleteById(id);
    }

    private void deleteById(int id) {
        WiseSaying target = wiseSayingRepository.findById(id);
        if (target == null) {
            System.out.println(id + "번 명언은 존재하지 않습니다.");
            return;
        }

        wiseSayingRepository.delete(id);
        System.out.println(id + "번 명언이 삭제되었습니다.");
    }

    //============ 수정 (번호 직접 입력) ============//
    public void actionModify() {
        System.out.print("수정할 명언 번호: ");
        String input = sc.nextLine().trim();

        int id = parseIdFromInput(input);
        if (id == -1) {
            return;
        }

        modifyById(id);
    }

    //============ 수정 (명령어 형식) ============//
    public void actionModify(Rq rq) {
        int id = rq.getIntParam("id", -1);
        if (id == -1) {
            System.out.println("올바른 형식이 아닙니다. (예: 수정?id=1)");
            return;
        }

        modifyById(id);
    }

    private void modifyById(int id) {
        WiseSaying target = wiseSayingRepository.findById(id);
        if (target == null) {
            System.out.println(id + "번 명언은 존재하지 않습니다.");
            return;
        }

        System.out.println("명언(기존) : " + target.getContent());
        System.out.print("명언 : ");
        String content = sc.nextLine().trim();

        System.out.println("작가(기존) : " + target.getAuthor());
        System.out.print("작가 : ");
        String author = sc.nextLine().trim();

        target.modify(content, author);
    }

    private int parseIdFromInput(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("번호는 숫자로 입력해주세요.");
            return -1;
        }
    }
}
