import java.util.Scanner;

public class App {
    public void run() {
        Scanner sc = new Scanner(System.in);
        int lastId = 0;

        WiseSaying[] wiseSayings = new WiseSaying[10];
        int lastWiseSayingIndex = -1;

        System.out.println("==명언 앱==");


        while (true) {
            System.out.print("명령)");
            String cmd = sc.nextLine();

            if (cmd.equals("종료")) {
                break;
            }

            else if (cmd.equals("등록")) {
                System.out.print("명언 :");
                String content = sc.nextLine();
                System.out.print("작가:");
                String author = sc.nextLine();

                WiseSaying wiseSaying = new WiseSaying();

                wiseSaying.id = ++lastId;
                wiseSaying.author = author;
                wiseSaying.content = content;


                wiseSayings[++lastWiseSayingIndex] = wiseSaying;


                System.out.println(lastId + "번 명언이 등록 되었습니다.");

            } else if (cmd.equals("목록")) {
                System.out.println("번호 / 작가 / 명언");
                System.out.println("-----------------");
                for (int i = 0; i <= lastWiseSayingIndex; i++) {
                    WiseSaying foundWiseSaying = wiseSayings[i];
                    System.out.println(foundWiseSaying.id + "/" + foundWiseSaying.author + "/" + foundWiseSaying.content);
                }

            } else {
                System.out.println("올바른 명령어가 아닙니다");
            }


        }


    }
}

