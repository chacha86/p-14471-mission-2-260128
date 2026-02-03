package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    Scanner scanner = new Scanner(System.in);
    List<WiseSaying> wiseSayings = new ArrayList<>();
    private int lastId = 0;

    public void run() {
        System.out.println("== 명언 앱 ==");
        int id = 1;

        while(true){
            System.out.print("명령) ");
            String cmd = scanner.nextLine();

            if(cmd.equals("종료")){
                break;
            }
            else if (cmd.equals("등록")) {
                actionWrite();
            }
            else if(cmd.equals("목록")) {
               actionList();
            } else if (cmd.startsWith("삭제")) {
                actionDelete(cmd);
            } else {
                System.out.println("잘못된 입력");
            }
        }

    }

    private void actionDelete(String cmd) {
        int num = Integer.parseInt(cmd.substring(cmd.length() - 1));

        for(int i = 0; i < wiseSayings.size(); i++){
            if(wiseSayings.get(i).id == num){
                wiseSayings.remove(i);
                System.out.println(num+"번 명언이 삭제되었습니다.");
                break;
            }
        }
    }

    private void actionList() {
        actionList();
        System.out.println("번호 / 작가 / 명언");
        System.out.println("----------------------");

        for (int i = wiseSayings.size() - 1; i >= 0; i--) {
            System.out.println(wiseSayings.get(i).id + " / " + wiseSayings.get(i).author + " / " + wiseSayings.get(i).content);
        }
    }

    private void actionWrite() {
        System.out.print("명언 : ");
        String content = scanner.nextLine();
        System.out.print("작가 : ");
        String author = scanner.nextLine();

        write(content ,author);
        System.out.println(lastId + "번 명언이 등록되었습니다.");
    }
    
    private void write(String content, String author) {
        WiseSaying wiseSaying = new WiseSaying(++lastId, content, author);
        wiseSayings.add(wiseSaying);
    }

}
