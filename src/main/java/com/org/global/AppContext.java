package com.org.global;

import com.org.system.controller.SystemController;
import com.org.wisesaying.controller.WiseSayingController;
import com.org.wisesaying.repository.WiseSayingRepository;
import com.org.wisesaying.service.WiseSayingService;

public class AppContext {

    public static final WiseSayingRepository wiseSayingRepository = new WiseSayingRepository();
    public static final WiseSayingService wiseSayingService = new WiseSayingService();
    public static final WiseSayingController wiseSayingController = new WiseSayingController();
    public static final SystemController systemController = new SystemController();

}
