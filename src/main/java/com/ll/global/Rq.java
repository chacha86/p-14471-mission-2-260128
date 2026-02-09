package com.ll.global;

import java.util.HashMap;
import java.util.Map;

public class Rq {
    //행위? 파라미터
    //수전 ? id=1&title=aaa&body=bbb 이런 형태다.
    //뒤의 파라미터 값들을 이름 붙여 저장한다.

    private String action;
    private Map<String,String> paramMap;

    public Rq(String cmd) {

        paramMap = new HashMap<>();
        String[] cmdBits = cmd.split("\\?");
        this.action = cmdBits[0];
        String params = cmdBits.length > 1 ? cmdBits[1] : "";
        String[] paramBits = params.split("&");
        //선언형 방식

        for (String param : paramBits) {
            String[] p = param.split("=");
            String key = p[0];
            String value = p.length > 1 ? p[1] : "";
            paramMap.put(key, value);
        }

        //스트림방식으로 구현
//        Arrays.stream(paramBits) //[id=1,title=21]
//                .map((param)->{
//                    return param.split("=");
//                })//id = 1
//                .filter((check)->{
//                    return check.length==2 && check[0] !=null &&check[1]!=null;
//                })//["id","1"]
//                .collect(
//                        Collectors.toMap(
//                                bits->bits[0],
//                                bits->bits[1]
//                        )
//                );

        //내가 만든거
//        String[] inform  = cmdBits[1].split("&");
//        for (int i = 0; i < inform.length; i++) {
//            String[] detail=inform[i].split("=");
//            this.paramMap.put(detail[0],detail[1]);
//        }

    }

    public String getAction() {
        return action;
    }

    public String getParam(String key,String defaultValue) {
        //내가 만든거
//        if(paramMap.containsKey(key)){
//            return Integer.parseInt(paramMap.get(key));
//        }
        if(paramMap.containsKey(key)){
            return paramMap.get(key);
        }
        return defaultValue;
    }

    public int getParamAsInt(String key, int defaultValue) {
        try{
            return Integer.parseInt(paramMap.get(key));
        }catch (NumberFormatException e){
            return defaultValue;
        }

    }
}
