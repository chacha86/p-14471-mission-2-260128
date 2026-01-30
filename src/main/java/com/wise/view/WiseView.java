package com.wise.view;

import com.wise.model.WiseSaying;

import java.util.List;

public class WiseView {
    public void showWriteContent(){
        System.out.print("명언 : ");
    }
    public void showWriteAuthor(){
        System.out.print("작가 : ");
    }
    public void showWiseID(int id){
        System.out.println(id + "번 명언이 등록되었습니다.");
    }
    public void showList(List<WiseSaying> wss){
        System.out.println("번호 / 작가 / 명언");
        System.out.println("---------------------");
        for (int i = wss.size()-1; i >= 0; i--) {
            if(wss.get(i)==null) continue;
            System.out.println(wss.get(i).getId() + " / " +
                                wss.get(i).getAuthor() + " / " +
                                wss.get(i).getContent());
        }
    }
    public void showDelete(int id){
        System.out.println(id + "번 명언이 삭제되었습니다.");
    }

    public void showDeleteException(int id){
        System.out.println(id + "번 명언은 존재하지 않습니다.");
    }

    public void showOriginalData(String label, String value) {
        System.out.println(label + "(기존) : " + value);
    }
}
