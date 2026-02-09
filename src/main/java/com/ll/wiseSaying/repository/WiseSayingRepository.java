package com.ll.wiseSaying.repository;


import com.ll.wiseSaying.entity.WiseSaying;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

public class WiseSayingRepository {

    private List<WiseSaying> wiseSayings = new ArrayList<>();
    private int lastId = 0;


    public WiseSaying findById(int id) {

        int foundedIndex = findIndexById(id);

        if (foundedIndex == -1) {
            return null;
        }

        return wiseSayings.get(foundedIndex);
    }

    private int findIndexById(int id) {

//        for (int i = 0; i < wiseSayings.size(); i++) {
//            WiseSaying foundedWiseSaying = wiseSayings.get(i);
//            if (id == foundedWiseSaying.getId()) {
//                return i;
//            }
//        }

        return IntStream
                .range(0, wiseSayings.size())
                .filter((i) -> wiseSayings.get(i).getId() == id)
                .findFirst()
                .orElse(-1);

    }

    public List<WiseSaying> findList() {
        List<WiseSaying> wiseSayingList = new ArrayList<>();


        for (WiseSaying wiseSaying : wiseSayings.reversed()) {
            wiseSayingList.add(wiseSaying);
        }

        return wiseSayingList;
    }

    public boolean delete(int deleteTarget) {

//        int foundIndex = findIndexById(deleteTarget);
//
//        if(foundIndex ==-1) return false;
//
//        wiseSayings.remove(foundIndex);
//
        return wiseSayings.removeIf((wiseSaying)-> wiseSaying.getId() ==deleteTarget);
        //단, removeIf는 wiseSaying을 전체 순회한다.
    }

    public WiseSaying save(WiseSaying wiseSaying) {

        if (wiseSaying.getId() == 0) {//값이 없을떄 추가하고 반환하고 끝남
            wiseSaying.setId(++lastId);
            wiseSayings.add(wiseSaying);
            wiseSaying.setCreateDate(LocalDateTime.now());
            wiseSaying.setModifyDate(LocalDateTime.now());
        }else{//수정코드일때만 실행되어야 한다.
            wiseSaying.setModifyDate(LocalDateTime.now());
        }
        return wiseSaying;
    }



}
