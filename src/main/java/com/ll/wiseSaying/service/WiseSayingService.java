package com.ll.wiseSaying.service;

import com.ll.global.AppContext;
import com.ll.wiseSaying.entity.WiseSaying;
import com.ll.wiseSaying.repository.WiseSayingRepository;

import java.util.List;

public class WiseSayingService {

    WiseSayingRepository wiseSayingRepository = AppContext.wiseSayingRepository;

    public WiseSaying findById(int id) {

        return wiseSayingRepository.findById(id);
    }

    public List<WiseSaying> findList() {
        return wiseSayingRepository.findList();
    }

    public void modify(WiseSaying wiseSaying, String content, String author) {
        wiseSaying.setAuthor(author);
        wiseSaying.setContent(content);

        wiseSayingRepository.save(wiseSaying);
    }

    public boolean delete(int id) {
        return wiseSayingRepository.delete(id);
    }


    public WiseSaying write(String content, String author) {
        WiseSaying wiseSaying = new WiseSaying(0,content,author);
        return wiseSayingRepository.save(wiseSaying);
    }
}
