package com.wise.controller;

import com.wise.model.WiseSaying;
import com.wise.view.WiseView;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class WiseController {
    Scanner sc = new Scanner(System.in);
    private static List<WiseSaying> wiseSayings = new ArrayList<>();
    WiseView view = new WiseView();

    public void write(){

        view.showWriteContent();
        String content = sc.nextLine().trim();

        view.showWriteAuthor();
        String author = sc.nextLine().trim();

        WiseSaying ws = new WiseSaying(content,author);
        wiseSayings.add(ws);

        view.showWiseID(ws.getId());
    }

    public void read(){
        view.showList(wiseSayings);
    }

    public int split(String command){
        String[] commands = command.split("=");
        return Integer.parseInt(commands[commands.length-1]);
    }

    public int find(int id){
        if(wiseSayings.getLast().getId()<id) return id;
        for(int i=0;i<id;i++){
            if(wiseSayings.get(i).getId()==id) return i;
        }
        return id;
    }

    public void delete(String command){
        int id = this.split(command);
        int index = find(id);
        if(index==id){
            view.showDeleteException(id);
            return;
        }
        wiseSayings.remove(index);
        view.showDelete(id);
    }

    public void modify(String command){
        int id = this.split(command);
        int index = find(id);
        if(index==id){
            view.showDeleteException(id);
            return;
        }
        view.showOriginalData("명언",wiseSayings.get(index).getContent());
        view.showWriteContent();
        String content = sc.nextLine().trim();
        view.showOriginalData("작가", wiseSayings.get(index).getAuthor());
        String author = sc.nextLine().trim();

        WiseSaying ws = wiseSayings.get(index);
        ws.setContent(content);
        ws.setAuthor(author);
    }
}
