package org.example;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main { // <--- 1. 클래스 시작! 이게 꼭 있어야 해요.
    public static void main(String[] args) {
        System.out.println("== 명언 앱 ==");
        int id = 0;
        List<WiseSaying> wiseSayings = new ArrayList<>();

        Scanner sc = new Scanner(System.in);


        // 팁: 입력을 받기 전에 안내 문구를 먼저 띄우면 더 보기 좋습니다.

        while(true){
            System.out.print("명령) ");
            String line = sc.nextLine();
            if(line.equals("등록")){
                id++;
                actionwrite(sc,wiseSayings,id);
                System.out.println(id+"번 명언이 등록되었습니다.");
            } else if (line.equals("목록")) {
                actionlist(wiseSayings);

            } else if (line.equals("삭제")) {
                System.out.print("?"+id+"=");
                String num = sc.nextLine();
                int Rnum = Integer.parseInt(num);
                delete(wiseSayings,Rnum);

                
            } else if (line.equals("수정")) {
                System.out.print("?"+id+"=");
                actionupdate(wiseSayings,id, sc);
            } else{
                break;
            }
        }



    }

    private static void actionwrite(Scanner sc, List<WiseSaying> list, int id){

            System.out.print("명언: ");
            String content = sc.nextLine();
            System.out.print("작가: ");
            String author = sc.nextLine();

            WiseSaying ws = new WiseSaying(id,author,content);
            list.add(ws);


    }

    private  static void actionlist(List<WiseSaying> list){
        System.out.println("번호 / 작가 / 명언");
        System.out.println("----------------------");
        for (int i = list.size() - 1; i >= 0; i--) {
            WiseSaying ws = list.get(i);
            System.out.printf("%d / %s / %s\n", ws.id, ws.author, ws.content);
        }

    }
    
    private static void delete(List<WiseSaying> list, int Rnum){
        WiseSaying found = null;
        for(WiseSaying ws : list){
            if (ws.id == Rnum){
                found = ws;
                break;

            }
        }

        if (found != null) {
            list.remove(found); // 리스트에서 이 봉투를 제거
            System.out.println(Rnum + "번 명언이 삭제되었습니다.");
        } else {
            System.out.println(Rnum + "번 명언은 존재하지 않습니다.");
        }
    }

    private static void actionupdate(List<WiseSaying> list, int Lnum, Scanner sc){
        WiseSaying found = null;
        for(WiseSaying ws : list){
            if (ws.id == Lnum){
                found = ws;
                break;

            }
        }
        if (found != null) {
            // 1. 기존 데이터 출력
            System.out.println("명언(기존) : " + found.content);
            System.out.println("작가(기존) : " + found.author);

            // 2. 새 데이터 입력받기
            System.out.print("명언 : ");
            found.content = sc.nextLine(); // 입력받자마자 바로 덮어쓰기!

            System.out.print("작가 : ");
            found.author = sc.nextLine();

            System.out.println(Lnum + "번 명언이 수정되었습니다.");
        } else {
            System.out.println(Lnum + "번 명언은 존재하지 않습니다.");
        }


    }


}
