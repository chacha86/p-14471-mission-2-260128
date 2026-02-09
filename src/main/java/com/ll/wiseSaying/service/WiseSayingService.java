package com.ll.wiseSaying.service;

import com.ll.global.AppContext;
import com.ll.wiseSaying.entity.WiseSaying;
import com.ll.wiseSaying.repository.WiseSayingRepository;

import java.time.LocalDateTime;
import java.util.List;

public class WiseSayingService {

    WiseSayingRepository wiseSayingRepository = AppContext.wiseSayingRepository;

    public WiseSaying findById(int id) {
        return wiseSayingRepository.findById(id);
    }

    public void modify(WiseSaying wiseSaying, String content, String author) {
        wiseSaying.setAuthor(author);
        wiseSaying.setContent(content);
        wiseSayingRepository.save(wiseSaying);
    }

    public boolean delete(int deleteTarget) {
//        int foundIndex = findIndexById(deleteTarget);
//
//        if(foundIndex ==-1) return false;
//
//        wiseSayings.remove(foundIndex);
//
        return wiseSayingRepository.delete(deleteTarget);
        //단, removeIf는 wiseSaying을 전체 순회한다.
    }

    public List<WiseSaying> findList() {
        return wiseSayingRepository.findList();
    }

    public WiseSaying wirte(String content,String author) {
        //데이터를 처리하는 비즈니스 로직
        WiseSaying wiseSaying = new WiseSaying(0, content, author);


        return wiseSayingRepository.save(wiseSaying);
    }

}
