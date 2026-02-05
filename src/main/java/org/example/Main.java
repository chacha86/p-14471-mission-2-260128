package org.example;
//main 함수에서 실행 시, static 제약 영향 때문에, 소스코드를 별도로 분리해서 관리

public class Main {
    public static void main(String[] args) {
        App app = new App();
        app.run();
    }
}