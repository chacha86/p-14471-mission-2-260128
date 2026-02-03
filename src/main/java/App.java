import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {

    Scanner sc = new Scanner(System.in);

    List<WiseSaying> ws = new ArrayList<>();
    int lastId = -1;

    public void run() {

        System.out.println("== 명언 앱 ==");

        while (true) {
            System.out.print("명령) ");
            String cmd = sc.nextLine();

            if (cmd.equals("종료")) return;

            if (cmd.equals("등록")) {
                actionWrite();

            } else if (cmd.equals("목록")) {
                actionList();

            } else if (cmd.startsWith("삭제?id=")) {
                actionDelete(cmd);

            } else if (cmd.startsWith("수정?id=")) {
                actionModify(cmd);
            }
        }
    }

    private void actionWrite() {
        System.out.print("명언 : ");
        String content = sc.nextLine();
        System.out.print("작가 : ");
        String author = sc.nextLine();
        write(content, author);
        
        System.out.println((lastId + 1) + "번 명언이 등록되었습니다.");
    }

    private void write(String content,  String author) {
        WiseSaying wiseSaying = new WiseSaying();
        wiseSaying.content = content;
        wiseSaying.author = author;
        ws.add(wiseSaying);
        wiseSaying.id = ++lastId;
    }

    private void actionList() {
        System.out.println("번호 / 작가 / 명언");
        System.out.println("--------------------");

        for (int i = lastId; i >= 0; i--) {
            if (ws.get(i).content != null && ws.get(i).author != null) {
                System.out.println((ws.get(i).id + 1) + " / " + ws.get(i).author + " / " + ws.get(i).content);
            }
        }
    }

    private void actionDelete(String cmd) {
        String idPart = cmd.substring(6);
        int id = Integer.parseInt(idPart) - 1;

        if (ws.get(id).content == null && ws.get(id).author == null) {
            System.out.println((id + 1) + "번 명언은 존재하지 않습니다.");
            return;
        }

        ws.get(id).content = null;
        ws.get(id).author = null;
        System.out.println((id + 1) + "번 명언이 삭제되었습니다.");
    }

    private void actionModify(String cmd) {
        String idPart = cmd.substring(6);
        int id = Integer.parseInt(idPart) - 1;

        if ((ws.get(id).content == null && ws.get(id).author == null) || id > lastId) {
            System.out.println(id + "번 명언은 존재하지 않습니다.");
            return;
        }

        System.out.print("명언(기존) : " + ws.get(id).content);
        System.out.print("명언 : ");
        ws.get(id).content = sc.nextLine();

        System.out.print("작가(기존) : " + ws.get(id).author);
        System.out.print("작가 : ");
        ws.get(id).author = sc.nextLine();
    }
}
