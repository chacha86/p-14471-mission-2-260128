package com.org.wisesaying.repository;

import com.org.wisesaying.entity.WiseSaying;

public class WiseSayingRepository {

    private WiseSaying[] data;
    private int size;      // 현재 저장된 개수
    private int lastId;    // 마지막으로 발급된 id

    public WiseSayingRepository() {
        this.data = new WiseSaying[10]; // 시작 용량 10
        this.size = 0;
        this.lastId = 0;
    }

    public WiseSaying save(String content, String author) {
        int newId = ++lastId;
        WiseSaying wiseSaying = new WiseSaying(newId, content, author);

        ensureCapacity();
        data[size++] = wiseSaying;

        return wiseSaying;
    }

    public WiseSaying[] findAll() {
        WiseSaying[] result = new WiseSaying[size];
        for (int i = 0; i < size; i++) {
            result[i] = data[i];
        }
        return result;
    }

    public int count() {
        return size;
    }

    public WiseSaying findById(int id) {
        for (int i = 0; i < size; i++) {
            if (data[i].getId() == id) {
                return data[i];
            }
        }
        return null;
    }

    public boolean delete(int id) {
        for (int i = 0; i < size; i++) {
            if (data[i].getId() == id) {
                for (int j = i; j < size - 1; j++) {
                    data[j] = data[j + 1];
                }
                data[--size] = null;
                return true;
            }
        }
        return false;
    }

    private void ensureCapacity() {
        if (size < data.length) return;

        WiseSaying[] newArr = new WiseSaying[data.length * 2];
        for (int i = 0; i < data.length; i++) {
            newArr[i] = data[i];
        }
        data = newArr;
    }
}
