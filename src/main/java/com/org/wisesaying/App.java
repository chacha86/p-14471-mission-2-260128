package com.org.wisesaying;

import com.org.wisesaying.service.WiseSayingService;

/**
 * 진입점 역할만 담당.
 * 실제 앱 실행 로직은 WiseSayingService 로 위임한다.
 */
public class App {

    private final WiseSayingService wiseSayingService = new WiseSayingService();

    public void run() {
        wiseSayingService.run();
    }
}
