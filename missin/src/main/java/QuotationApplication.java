import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Quotation {
    int id;
    String content;
    String author;

    Quotation(int id, String content, String author) {
        this.id = id;
        this.content = content;
        this.author = author;
    }
}

public class QuotationApplication {
    private static final Scanner scanner = new Scanner(System.in);
    private final List<Quotation> quotations = new ArrayList<>();
    private int nextId = 1;

    public static void main(String[] args) {
        new QuotationApplication().run();
    }

    void run() {
        System.out.println("== 명언 앱 ==");
        while (true) {
            System.out.print("명령) ");
            String command = scanner.nextLine().trim();
            if (command.equals("종료")) break;
            processCommand(command);
        }
    }

    void processCommand(String command) {
        if (command.equals("등록")) register();
        else if (command.equals("목록")) list();
        else if (command.startsWith("삭제?id=")) delete(command);
        else if (command.startsWith("수정?id=")) modify(command);
    }

    void register() {
        System.out.print("명언 : ");
        String content = scanner.nextLine().trim();
        System.out.print("작가 : ");
        String author = scanner.nextLine().trim();
        
        Quotation q = new Quotation(nextId++, content, author);
        quotations.add(q);
        System.out.printf("%d번 명언이 등록되었습니다.\n", q.id);
    }

    void list() {
        if (quotations.isEmpty()) {
            System.out.println("등록된 명언이 없습니다.");
            return;
        }
        System.out.println("번호 / 작가 / 명언");
        System.out.println("--------------------");
        // 역순 출력
        for (int i = quotations.size() - 1; i >= 0; i--) {
            Quotation q = quotations.get(i);
            System.out.printf("%d / %s / %s\n", q.id, q.author, q.content);
        }
    }

    void delete(String command) {
        String idStr = command.substring(7);
        int id = Integer.parseInt(idStr);
        
        int index = findIndexById(id);
        if (index == -1) {
            System.out.printf("%d번 명언은 존재하지 않습니다.\n", id);
            return;
        }
        
        quotations.remove(index);
        System.out.printf("%d번 명언이 삭제되었습니다.\n", id);
    }

    void modify(String command) {
        String idStr = command.substring(7);
        int id = Integer.parseInt(idStr);
        
        int index = findIndexById(id);
        if (index == -1) {
            System.out.printf("%d번 명언은 존재하지 않습니다.\n", id);
            return;
        }
        
        Quotation q = quotations.get(index);
        System.out.printf("명언(기존) : %s\n", q.content);
        System.out.print("명언 : ");
        q.content = scanner.nextLine().trim();
        
        System.out.printf("작가(기존) : %s\n", q.author);
        System.out.print("작가 : ");
        q.author = scanner.nextLine().trim();
    }

    private int findIndexById(int id) {
        for (int i = 0; i < quotations.size(); i++) {
            if (quotations.get(i).id == id) return i;
        }
        return -1;
    }
}