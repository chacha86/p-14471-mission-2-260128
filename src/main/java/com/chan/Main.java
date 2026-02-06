package com.chan;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String wiseSaying ="";
        String author ="";
        int num=0;
        System.out.println("==명언 앱==");

        while(true){

            System.out.print("명령) ");
            String cmd=sc.nextLine();

            if(cmd.equals("종료")){
                break;
            }
            else if(cmd.equals("등록")){
                System.out.print("명언 : ");
                wiseSaying = sc.nextLine();
                System.out.print("작가 : ");
                author = sc.nextLine();

                num++;
                System.out.println("%d번 명언이 등록되었습니다.".formatted(num));

            }
            else if(cmd.equals("목록")){
                System.out.println("번호 / 작가 / 명언");
                System.out.println("-------------------------");
                System.out.println("%d / %s / %s".formatted(num,author,wiseSaying));


            }
        }
    }
}
