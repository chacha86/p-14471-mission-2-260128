package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Quote> quoteList = new ArrayList<>();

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
                Quote quote = new Quote(id, wiseSaying, author);
                quoteList.add(quote);

                id++;
            }
            else if(a.equals("목록")) {
                System.out.println("번호 / 작가 / 명언");
                System.out.println("----------------------");

                for (int i = quoteList.size() - 1; i >= 0; i--) {
                    System.out.println(quoteList.get(i).id + " / " + quoteList.get(i).author + " / " + quoteList.get(i).wiseSaying);
                }


            } else if (a.startsWith("삭제")) {
                int num = Integer.parseInt(a.substring(a.length() - 1));

                for(int i = 0; i < quoteList.size(); i++){
                    if(quoteList.get(i).id == num){
                        quoteList.remove(i);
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


class Quote {
    int id;
    String wiseSaying;
    String author;

    public Quote(int id, String wiseSaying, String author) {
        this.id = id;
        this.wiseSaying = wiseSaying;
        this.author = author;
    }
}