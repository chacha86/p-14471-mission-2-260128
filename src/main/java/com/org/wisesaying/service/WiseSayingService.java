package com.org.wisesaying.service;

import com.org.global.Rq;
import com.org.system.controller.SystemController;
import com.org.wisesaying.controller.WiseSayingController;

import java.util.Scanner;

/**
 * App 에 있던 메인 루프/메뉴/명령 분기 기능을 담당하는 서비스.
 * - 콘솔 입력 처리
 * - 종료 여부 판단
 * - 컨트롤러로 기능 위임
 */
public class WiseSayingService {

    private final Scanner sc = new Scanner(System.in);
    private final SystemController systemController;
    private final WiseSayingController wiseSayingController;

    public WiseSayingService() {
        this.systemController = new SystemController();
        this.wiseSayingController = new WiseSayingController();
    }

    public WiseSayingService(SystemController systemController, WiseSayingController wiseSayingController) {
        this.systemController = systemController;
        this.wiseSayingController = wiseSayingController;
    }

    public void run() {
        System.out.println("== 명언 앱 ==");

        while (true) {
            System.out.print("1.명언등록 2.명언목록 3.명언삭제 4.명언수정 5.종료 : ");
            String cmd = sc.nextLine().trim();
            Rq rq = new Rq(cmd);

            if (isExitCommand(cmd)) {
                systemController.exit();
                break;
            }

            dispatchCommand(cmd, rq);
        }

        sc.close();
    }

    private boolean isExitCommand(String cmd) {
        return cmd.equals("5") || cmd.equals("종료");
    }

    private void dispatchCommand(String cmd, Rq rq) {
        if (cmd.equals("1") || cmd.equals("명언등록")) {
            wiseSayingController.actionWrite();
        } else if (cmd.equals("2") || cmd.equals("명언목록")) {
            wiseSayingController.actionList();
        } else if (cmd.equals("3") || cmd.equals("명언삭제")) {
            wiseSayingController.actionDelete();
        } else if (cmd.equals("4") || cmd.equals("명언수정")) {
            wiseSayingController.actionModify();
        } else if (cmd.startsWith("삭제?id=")) {
            wiseSayingController.actionDeleteById(rq);
        } else if (cmd.startsWith("수정?id=")) {
            wiseSayingController.actionModify(rq);
        } else {
            System.out.println("알 수 없는 명령입니다.");
        }
    }
}
