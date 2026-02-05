package org.example;
import java.util.Scanner;

public class App {
    //인스턴스 변수로, 해당 클래스 내 모든 함수가 공유 가능
    Scanner sc = new Scanner(System.in);
    int lastId = 0; //n번째 명언
    WiseSaying[] wiseSayings = new WiseSaying[10];
    int lastWiseSayingIndex = -1;

    public void run()
    {
        System.out.println("== 명언 앱 ==");


        while (true)
        {
            System.out.print("명령) ");
            String cmd = sc.nextLine(); // 입력값 받기

            if(cmd.equals("종료"))    //문자열이 같은지는 ==가 아닌,  str1.equals("비교문자")
            {
                break;
            }
            else if(cmd.equals("등록"))
            {
                actionWrite();
            }
            else if(cmd.equals("목록"))
            {
                actionList();
            }
        }
    }

    public void actionWrite()
    {
        System.out.print("명언: ");
        String content = sc.nextLine();
        System.out.print("작가: ");
        String author = sc.nextLine();

        WiseSaying wiseSaying = write(content, author);

        System.out.println(lastId + "번 명언이 등록되었습니다.");
    }

    public void actionList()
    {
        System.out.println("번호 / 작가 / 명언");
        System.out.println("----------------------");

        for(int i = lastWiseSayingIndex; i >= 0 ; i--) //비순차, 인덱스값이기에 포함(>=)
        //  for(int i = 0; i <= lastWiseSayingIndex; i++) // 순차
        {
            WiseSaying foundedWiseSaying = wiseSayings[i];
            System.out.println(foundedWiseSaying.id + " / " + foundedWiseSaying.author + " / " + foundedWiseSaying.content);
        }
    }

    public WiseSaying write(String content, String author)
    {
        WiseSaying wiseSaying = new WiseSaying();
        wiseSaying.id = ++lastId;
        wiseSaying.author = author;
        wiseSaying.content = content;
        wiseSayings[++lastWiseSayingIndex] = wiseSaying;

        return wiseSaying;
    }

}

