package com.ll;


import com.ll.global.AppContext;
import com.ll.global.Rq;
import com.ll.system.controller.SystemController;
import com.ll.wiseSaying.controller.WIseSayingController;

import java.util.Scanner;

public class App {
    private Scanner sc = new Scanner(System.in);

    private SystemController systemController = AppContext.systemController;

    private WIseSayingController wIseSayingController = AppContext.wIseSayingController;


    public void run(){
        System.out.println("== 명언 앱 ==");
        while (true) {
            System.out.print("명령) ");
            String cmd = sc.nextLine();

            Rq rq = new Rq(cmd);//cmd 분석 객체

            //행위?파라미터 =>여기서 행위를 가지고 오고 싶은것
            String action =rq.getAction();

            if (action.equals("종료")) {
                systemController.exit();
                break;
            }
            if (action.equals("등록")) {
                wIseSayingController.actionWrite();
            } else if (action.equals("목록")) {
                wIseSayingController.actionList();
            } else if (action.startsWith("삭제")) {
                wIseSayingController.actionDelete(rq);
            } else if (action.startsWith("수정")) {
                wIseSayingController.actionModify(rq);
            }
        }

    }



}
