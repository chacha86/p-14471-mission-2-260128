package com.wise;

import com.wise.controller.WiseController;

import java.util.Scanner;

public class App {
    Scanner sc = new Scanner(System.in);
    public void run(){
        System.out.println("==명언 앱==");
        WiseController controller = new WiseController();

        while(true){
            System.out.print("명령) ");
            String command = sc.nextLine().trim();

            if(command.equals("종료")){
                break;
            }else if(command.equals("등록")){
                controller.write();
            }else if(command.equals("목록")){
                controller.read();
            }else if(command.startsWith("삭제")){
                controller.delete(command);
            }else if(command.startsWith("수정")){
                controller.modify(command);
            }
        }
    }
}
