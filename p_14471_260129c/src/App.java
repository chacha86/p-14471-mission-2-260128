import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    private Scanner sc;
    private List<WiseSaying> wiseSayings;
    private int lastId;

    public App() {
        sc = new Scanner(System.in);
        wiseSayings = new ArrayList<>();
        lastId = 0;
    }

    public void run() {
        System.out.println("== 명언 앱 ==");

        while (true) {
            System.out.print("명령) ");
            String cmd = sc.nextLine();

            if (cmd.equals("종료")) {
                System.out.println("종료합니다.");
                break;
            } else if (cmd.equals("등록")) {
                actionWrite();
            } else if (cmd.equals("목록")) {
                actionList();
            } else if (cmd.startsWith("삭제?")) {
                actionRemove(cmd);
            } else if (cmd.startsWith("수정?")) {
                actionModify(cmd);
            } else {
                System.out.println("잘못된 명령어입니다.");
            }
        }
    }

    private void actionWrite() {
        System.out.print("명언 : ");
        String content = sc.nextLine();
        System.out.print("작가 : ");
        String author = sc.nextLine();

        int id = ++lastId;
        WiseSaying wiseSaying = new WiseSaying(id, content, author);
        wiseSayings.add(wiseSaying);

        System.out.println(id + "번 명언이 등록되었습니다.");
    }

    private void actionList() {
        System.out.println("번호 / 작가 / 명언");
        System.out.println("----------------------");

        for (int i = wiseSayings.size() - 1; i >= 0; i--) {
            WiseSaying ws = wiseSayings.get(i);
            System.out.println(ws.id + " / " + ws.author + " / " + ws.content);
        }
    }

    private void actionRemove(String cmd) {
        int id = getParamId(cmd);
        if (id == -1) return;

        WiseSaying foundWiseSaying = findById(id);

        if (foundWiseSaying == null) {
            System.out.println(id + "번 명언은 존재하지 않습니다.");
            return;
        }

        wiseSayings.remove(foundWiseSaying);
        System.out.println(id + "번 명언이 삭제되었습니다.");
    }

    private void actionModify(String cmd) {
        int id = getParamId(cmd);
        if (id == -1) return;

        WiseSaying foundWiseSaying = findById(id);

        if (foundWiseSaying == null) {
            System.out.println(id + "번 명언은 존재하지 않습니다.");
            return;
        }

        System.out.println("명언(기존) : " + foundWiseSaying.content);
        System.out.print("명언 : ");
        foundWiseSaying.content = sc.nextLine();

        System.out.println("작가(기존) : " + foundWiseSaying.author);
        System.out.print("작가 : ");
        foundWiseSaying.author = sc.nextLine();
    }

    // ID 추출 편의 메서드
    private int getParamId(String cmd) {
        try {
            String[] cmdBits = cmd.split("\\?", 2);
            String[] queryBits = cmdBits[1].split("=", 2);
            return Integer.parseInt(queryBits[1]);
        } catch (Exception e) {
            System.out.println("명령어 형식이 잘못되었습니다. (예: 삭제?id=1)");
            return -1;
        }
    }

    // ID로 명언 찾기 편의 메서드
    private WiseSaying findById(int id) {
        for (WiseSaying ws : wiseSayings) {
            if (ws.id == id) return ws;
        }
        return null;
    }
}