import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    private Scanner sc = new Scanner(System.in);
    private final List<WiseSaying> wiseSayings = new ArrayList<>();
    private int lastId = 0;

    public void run() {
        System.out.println("== 명언 앱 ==");

        while(true) {
            System.out.print("명령) ");
            String cmd = sc.nextLine();

            if(cmd.equals("종료")) {
                break;
            } else if(cmd.equals("등록")) {
                add();
            } else if(cmd.equals("목록")) {
                getList();
            } else if(cmd.startsWith("삭제")) {
                delete(cmd);
            } else if(cmd.startsWith("수정")) {
                modify(cmd);
            }
        }
    }

    private void modify(String cmd) {
        int id = Integer.parseInt(cmd.split("=")[1]);

        WiseSaying ws = findWiseSayingById(id);
        if(ws == null) {
            System.out.println(id + "번 명언은 존재하지 않습니다.");
            return;
        }
        System.out.println("명언(기존) : " + ws.getContent());
        System.out.print("명언 : ");
        String newContent = sc.nextLine();
        System.out.println("작가(기존) : " + ws.getAuthor());
        System.out.print("작가 : ");
        String newAuthor = sc.nextLine();

        updateWiseSaying(ws, newContent, newAuthor);
    }

    private void updateWiseSaying(WiseSaying ws, String newContent, String newAuthor) {
        ws.setContent(newContent);
        ws.setAuthor(newAuthor);
    }

    private WiseSaying findWiseSayingById(int id) {
        for(WiseSaying ws : wiseSayings) {
            if(ws.getId() == id) {
                return ws;
            }
        }
        return null;
    }

    private void delete(String cmd) {
        int id = Integer.parseInt(cmd.split("=")[1]);

        boolean success = removeWiseSaying(id);

        if(!success) {
            System.out.println(id + "번 명언은 존재하지 않습니다.");
            return;
        }
        System.out.println(id + "번 명언이 삭제되었습니다.");
    }

    private boolean removeWiseSaying(int id) {
        // 해당 id를 가진 객체의 index를 찾은 후 삭제
        return wiseSayings.removeIf((ws -> ws.getId() == id));
    }

    private void getList() {
        System.out.println("번호 / 작가 / 명언");
        System.out.println("----------------------");
        List<WiseSaying> reversedList = wiseSayings.reversed();

        for(WiseSaying ws : reversedList) {
            System.out.println(ws.getId() + " / "  + ws.getAuthor() + " / " + ws.getContent());
        }
    }

    private void add() {
        System.out.print("명언 : ");
        String content = sc.nextLine();
        System.out.print("작가 : ");
        String author = sc.nextLine();

        saveWiseSaying(content, author);

        System.out.println(lastId + "번 명언이 등록되었습니다.");
    }

    private void saveWiseSaying(String content, String author) {
        WiseSaying ws = new WiseSaying(++lastId, content, author);
        wiseSayings.add(ws);
    }
}
