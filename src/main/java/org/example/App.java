package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class App {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int lastId = 0;
    List<Quote> quotes = new ArrayList<>();
    String regex = "^id=([0-9]*)$";
    Pattern p = Pattern.compile(regex);

    public void run() throws IOException {
        System.out.println("== 명언 앱 ==");
        while (true) {
            System.out.print("명령) ");
            String cmdLine = br.readLine();
            String[] cmd = cmdLine.split("\\?");
            switch (cmd[0]) {
                case "종료":
                    return;
                case "등록":
                    addQuote();
                    break;
                case "목록":
                    showQuotes();
                    break;
                case "삭제":
                    deleteQuote(cmd[1]);
                    break;
                case "수정":
                    updateQuote(cmd[1]);
                    break;
                default:
                    System.out.println("해당 명령어는 존재하지 않습니다.");
            }
        }
    }

    private void addQuote() throws IOException {
        System.out.print("명언: ");
        String quote = br.readLine();
        System.out.print("작가: ");
        String quoter = br.readLine();

        Quote q = new Quote(++lastId, quote, quoter);
        quotes.add(q);

        System.out.println(q.id + "번 명언이 등록되었습니다.");
    }

    private void showQuotes() {
        for (int i = quotes.size() - 1; i >= 0; i--) {
            System.out.println(quotes.get(i).getInfo());
        }
    }

    private void deleteQuote(String arg) {
        Matcher m = p.matcher(arg);
        if (!m.find()) {
            System.out.println("형식이 맞지 않습니다.");
            return;
        }

        String idStr = m.group(1);
        int id = Integer.parseInt(idStr);

        int i = getQuoteIdx(id);
        if (i == -1) {
            System.out.println(id + "번 명언은 존재하지 않습니다.");
            return;
        }
        quotes.remove(i);
        System.out.println(id + "번 명언이 삭제되었습니다.");
    }

    private void updateQuote(String arg) throws IOException {
        Matcher m = p.matcher(arg);
        if (!m.find()) {
            System.out.println("형식이 맞지 않습니다.");
            return;
        }

        String idStr = m.group(1);
        int id = Integer.parseInt(idStr);
        int i = getQuoteIdx(id);
        if (i == -1) {
            System.out.println(id + "번 명언은 존재하지 않습니다.");
            return;
        }

        Quote q = getQuote(i);

        System.out.println("명언(기존) : " + q.quote);
        System.out.print("명언: ");
        q.quote = br.readLine();
        System.out.println("작가(기존) : " + q.quoter);
        System.out.print("작가: ");
        q.quoter = br.readLine();

        quotes.set(i, q);
    }

    private int getQuoteIdx(int id) {
        for (int i = 0; i < quotes.size(); i++) {
            if (quotes.get(i).id == id) {
                return i;
            }
        }
        return -1;
    }

    private Quote getQuote(int idx) {
        return quotes.get(idx);
    }
}
