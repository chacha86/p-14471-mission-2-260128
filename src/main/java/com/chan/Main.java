package com.chan;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String cmd=sc.nextLine();

        System.out.println("==명언 앱==");
        while(true){
            System.out.print("명령) ");

            if(cmd.equals("종료")){
                break;
            }
            else if(cmd.equals("등록")){
                System.out.print("명언 : ");
                String wiseSaying = sc.nextLine();
                System.out.print("작가 : ");
                String author = sc.nextLine();
            }
        }
    }
}
