package org.example;

import java.util.ArrayList;
import java.util.List;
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

        List<WiseSaying> wiseSayingList = findList(); //배열 버전: WiseSaying[] foundedWiseSayings = findList();

        for(WiseSaying wiseSaying : wiseSayingList) //배열 버전: for(WiseSaying wiseSaying : foundedWiseSayings)
        {
            System.out.printf("%d / %s / %s\n", wiseSaying.id, wiseSaying.author, wiseSaying.content);
            //형식화된 출력을 할 때는, printf 사용 (줄바꿈 기능 x)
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

    public List<WiseSaying> findList()
    {
        List<WiseSaying> wiseSayingList = new ArrayList<>();

        for(int i= lastWiseSayingIndex; i >= 0; i--)
        {
            WiseSaying foundedWiseSaying = wiseSayings[i];
            wiseSayingList.add(foundedWiseSaying);
        }
        return wiseSayingList;
    }

    /* 배열버전 findList()
    public WiseSaying[] findList()
    {
        WiseSaying[] foundedWiseSayings = new WiseSaying[lastWiseSayingIndex+1];
        int foundedWiseSayingsIndex = -1;

        for(int i = lastWiseSayingIndex; i >= 0; i--)
        {
            WiseSaying foundedWiseSaying = wiseSayings[i];
            foundedWiseSayings[++foundedWiseSayingsIndex] = foundedWiseSaying;
        }
        return foundedWiseSayings;
    }
    */
}

