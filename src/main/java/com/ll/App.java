package com.ll;

import com.ll.global.AppContext;
import com.ll.global.Rq;
import com.ll.system.controller.SystenController;
import com.ll.wiseSaying.controller.WiseSayingController;

import java.util.Scanner;

public class App {

    private Scanner sc = new Scanner(System.in);
    private SystenController systenController = AppContext.systenController;
    private WiseSayingController wiseSayingcontroller = AppContext.wiseSayingController;

    public void run() {

        System.out.println("== 명언 앱 ==");

        while (true) {
            System.out.print("명령)");
            String cmd = sc.nextLine();

            Rq rq = new Rq(cmd); //cmd 분석 객체

            String action = rq.getAction();

            if (action.equals("종료")) {
                systenController.exit();
                break;
            } else if (action.equals("등록")) {
                wiseSayingcontroller.actionWrite();
            } else if (action.equals("목록")) {
                wiseSayingcontroller.actionList();
            } else if (action.startsWith("삭제")) {
                wiseSayingcontroller.actionDelete(rq);
            } else if (action.startsWith("수정")){
                wiseSayingcontroller.actionModify(rq);
            }
        }
    }



}
