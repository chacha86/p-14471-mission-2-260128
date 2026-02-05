package org.example;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int id = 0; //n번째 명언
        System.out.println("== 명언 앱 ==");


        while (true)
        {
            System.out.print("명령) ");
            String cmd = sc.nextLine(); // 입력값 받기

            if(cmd.equals("종료"))    //문자열이 같은지는 ==가 아닌,  str1.equals("비교문자")
            {
                break;
            }
            else if(cmd.equals("등록"))
            {
                System.out.print("명언: ");
                String wiseSaying = sc.nextLine();
                System.out.print("작가: ");
                String author = sc.nextLine();

                id++;
                System.out.println(id + "번 명언이 등록되었습니다.");
            }
        }


    }
}