package com.ll.wiseSaying.wiseSaying;

import java.util.*;

public class App {
    public void run() {

        Scanner sc = new Scanner(System.in);
        int idCnt = 0;
        List<WiseSaying> wiseSayings = new ArrayList<>();

        System.out.println("== 명언 앱 ==");

        while (true) {
            System.out.print("명령) ");
            String cmd = sc.nextLine().trim();
            if (cmd.equals("종료")) {
                break;
            } else if (cmd.equals("등록")) {
                System.out.print("명언: ");
                String content = sc.nextLine().trim();
                System.out.print("작가: ");
                String author = sc.nextLine().trim();

                idCnt++;
                WiseSaying wiseSaying = getWiseSaying(idCnt, author, content);

                wiseSayings.add(wiseSaying);

                System.out.printf("%d번 명언이 등록되었습니다.\n", wiseSaying.getId());

            }else if (cmd.equals("목록")){
                System.out.println("번호 / 작가 / 명언");
                System.out.println("-------------------");

                for (int i=wiseSayings.size()-1; i>=0; i--) {
                    WiseSaying ws = wiseSayings.get(i);
                    System.out.printf("%d / %s / %s\n", ws.id, ws.author, ws.content);
                };

            }else if(cmd.startsWith("삭제?id")){
                int id = Integer.parseInt(cmd.split("=")[1]);

                WiseSaying find = null;

                for (WiseSaying ws : wiseSayings) {
                    if(ws.getId() == id){
                        find = ws;
                        break;
                    }
                }

                if(find!=null){
                    wiseSayings.remove(find);
                    System.out.printf("%d번 명언이 삭제되었습니다. \n",id);
                }else{
                    System.out.printf("%d번 명언은 존재하지 않습니다.\n",id);
                }
            }else if(cmd.startsWith("수정?id")){
                int id = Integer.parseInt(cmd.split("=")[1]);

                WiseSaying find = null;
                for (WiseSaying ws : wiseSayings) {
                    if(ws.getId() == id){
                        find = ws;
                        break;
                    }
                }

                if(find!=null){
                    System.out.println("작가(기존) : " + find.getAuthor());
                    System.out.print("작가 : ");
                    String author = sc.nextLine().trim();

                    System.out.println("명언(기존) : " + find.getContent());
                    System.out.print("명언 : ");
                    String content = sc.nextLine().trim();

                    find.setAuthor(author);
                    find.setContent(content);
                }else{
                    System.out.printf("%d번 명언은 존재하지 않습니다.\n",id);
                }

            }
            else {
                System.out.println("-");
            }

        }


    }

    private static WiseSaying getWiseSaying(int idCnt, String content, String author) {
        return new WiseSaying(idCnt, content, author);
    }

}
