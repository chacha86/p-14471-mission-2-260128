package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<WiseSaying> wiseSayingList = new ArrayList<>();

        System.out.println("== 명언 앱 ==");
        int id = 1;

        while(true){
            System.out.print("명령) ");
            String a = scanner.nextLine();

            if(a.equals("종료")){
                break;
            }
            else if (a.equals("등록")) {
                System.out.print("명언 : ");
                String wiseSaying = scanner.nextLine();
                System.out.print("작가 : ");
                String author = scanner.nextLine();

                System.out.println(id + "번 명언이 등록되었습니다.");
                WiseSaying quote = new WiseSaying(id, wiseSaying, author);
                wiseSayingList.add(quote);

                id++;
            }
            else if(a.equals("목록")) {
                System.out.println("번호 / 작가 / 명언");
                System.out.println("----------------------");

                for (int i = wiseSayingList.size() - 1; i >= 0; i--) {
                    System.out.println(wiseSayingList.get(i).id + " / " + wiseSayingList.get(i).author + " / " + wiseSayingList.get(i).wiseSaying);
                }


            } else if (a.startsWith("삭제")) {
                int num = Integer.parseInt(a.substring(a.length() - 1));

                for(int i = 0; i < wiseSayingList.size(); i++){
                    if(wiseSayingList.get(i).id == num){
                        wiseSayingList.remove(i);
                        System.out.println(num+"번 명언이 삭제되었습니다.");
                        break;
                    }
                }
            } else {
                System.out.println("잘못된 입력");
            }
        }
    }
}


