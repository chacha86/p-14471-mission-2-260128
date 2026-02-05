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
            else if(cmd.startsWith("삭제"))
            {
                actionDelete(cmd);
            }
            else if(cmd.startsWith("수정"))
            {
                actionModify(cmd);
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

        //리스트 버전: List<WiseSaying> wiseSayingList = findList();
        WiseSaying[] foundedWiseSayings = findList();

        for(WiseSaying wiseSaying : foundedWiseSayings) //리스트 버전: for(WiseSaying wiseSaying : wiseSayingList)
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

    /* 리스트 버전 findList()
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
    */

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

    public void actionDelete(String cmd)
    {
        String idstr = cmd.split("=")[1];
        int id = Integer.parseInt(idstr);

        boolean rst = delete(id);

        if(!rst)
        {
            System.out.printf("%d번 명언은 존재하지 않습니다.\n", id);
            return;
        }

        System.out.printf("%d번 명언이 삭제되었습니다.\n", id);
    }

    public boolean delete(int deleteTarget)
    {
        int foundIndex = -1;

        for(int i = 0; i <= lastWiseSayingIndex; i++)
        {
            WiseSaying foundedWiseSaying = wiseSayings[i];
            if(deleteTarget == foundedWiseSaying.id)
            {
                foundIndex = i;
            }
        }

        if(foundIndex == -1) return false;

        for(int i = foundIndex; i < lastWiseSayingIndex; i++)
        {
            wiseSayings[i] = wiseSayings[i+1];
        }

        lastWiseSayingIndex--;
        return true;
    }

    public void actionModify(String cmd)
    {
        String idStr = cmd.split("=")[1];
        int id = Integer.parseInt(idStr);
        WiseSaying wiseSaying = findById(id);

        if(wiseSaying == null)
        {
            System.out.printf("%d번 명언은 존재하지 않습니다.\n", id);
            return;
        }

        System.out.printf("명언(기존) : %s\n", wiseSaying.content);
        System.out.print("명언 : ");
        String content = sc.nextLine();
        System.out.printf("작가(기존) : %s\n", wiseSaying.author);
        System.out.print("작가 : ");
        String author = sc.nextLine();

        modify(wiseSaying, author, content);
    }

    public void modify(WiseSaying wiseSaying, String author, String content)
    {
        wiseSaying.author = author;
        wiseSaying.content = content;
    }

    public WiseSaying findById(int modifyTarget)
    {
        for(int i = 0; i <= lastWiseSayingIndex; i++)
        {
            WiseSaying foundedWiseSaying = wiseSayings[i];
            if(modifyTarget == foundedWiseSaying.id)
            {
                return  wiseSayings[i];
            }
        }
        return null;
    }
}
