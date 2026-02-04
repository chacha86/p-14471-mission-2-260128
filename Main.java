package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("== 명언 앱 ==");
        Scanner sc = new Scanner(System.in);
        List<WiseSaying> wiseSayings = new ArrayList<>();
        int wiseSayingId = 0;

        while(true){
            System.out.print("명령) ");
            String cmd = sc.nextLine();
            WiseSaying wiseSaying = new WiseSaying();

            if(cmd.equals("종료")) return;
            else if(cmd.equals("등록")){
                System.out.print("명언 : ");
                wiseSaying.wisesaying = sc.nextLine();
                System.out.print("작가 : ");
                wiseSaying.author = sc.nextLine();
                wiseSaying.id = ++wiseSayingId;
                wiseSayings.add(wiseSaying);
                System.out.println("%d번 명언이 등록되었습니다.".formatted(wiseSayingId));
            }
            else if(cmd.equals("목록")){
                System.out.println("번호 / 작가 / 명언");
                System.out.println("----------------------");

                for(int i = wiseSayings.size() - 1; i >= 0; i--){
                    System.out.println(wiseSayings.get(i).id + " / " + wiseSayings.get(i).author + " / " + wiseSayings.get(i).wisesaying);
                }
            }
            else if(cmd.startsWith("삭제")){
                String deleteIdStr = cmd.split("=")[1];
                int deleteId = Integer.parseInt(deleteIdStr);
                boolean found = false;

                for(int i = 0; i < wiseSayings.size(); i++){
                    if(deleteId == wiseSayings.get(i).getId()){
                        wiseSayings.remove(i);
                        System.out.println("%d번 명언이 삭제되었습니다.".formatted(deleteId));
                        found = true;
                        break;
                    }
                }
                if(!found) System.out.println("%d번 명언은 존재하지 않습니다.".formatted(deleteId));
            }
            else if(cmd.startsWith("수정")){
                String modifyStr = cmd.split("=")[1];
                int modifyId = Integer.parseInt(modifyStr);
                boolean modified = false;

                for(int i = 0; i < wiseSayings.size(); i++){
                    if(modifyId == wiseSayings.get(i).getId()){
                        System.out.println("명언(기존) : %s".formatted(wiseSayings.get(i).getWisesaying()));
                        System.out.print("명언 : ");
                        wiseSayings.get(i).setWisesaying(sc.nextLine());
                        System.out.println("작가(기존) : %s".formatted(wiseSayings.get(i).getAuthor()));
                        System.out.print("작가 : ");
                        wiseSayings.get(i).setAuthor(sc.nextLine());
                        modified = true;
                        break;
                    }
                }
                if(!modified) System.out.println("%d번 명언은 존재하지 않습니다.".formatted(modifyId));
            }
        }
    }
}