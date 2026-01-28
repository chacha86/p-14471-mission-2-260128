package org.example;
import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Quote> quotes = new ArrayList<>();
        System.out.println("== 명언 앱 ==");

        String name;
        String author;
        int id = 1;

        while(true){
            System.out.print("명령) ");
            String a = scanner.nextLine();

            if(a.equals("종료")){
                return;
            }
            else if (a.equals("등록")) {
                System.out.print("명언 : ");
                name = scanner.nextLine();
                System.out.print("작가 : ");
                author = scanner.nextLine();

                System.out.println(id + "번 명언이 등록되었습니다.");
                Quote quote = new Quote(id, name, author);
                quotes.add(quote);

                id++;
            }
            else if(a.equals("목록")){
                System.out.println("번호 / 작가 / 명언");
                System.out.println("----------------------");

                for(int i = quotes.size() - 1; i >= 0; i--){
                    Quote quote = quotes.get(i);
                    System.out.println(quote.id + " / " + quote.author + " / " + quote.name);
                }
            }
            else {
                System.out.println("잘못된 입력");
            }
        }
    }
}


class Quote {
    int id;
    String name;
    String author;

    public Quote(int id, String name, String author) {
        this.id = id;
        this.name = name;
        this.author = author;
    }
}