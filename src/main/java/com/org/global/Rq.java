package com.org.global;

import java.util.HashMap;
import java.util.Map;

public class Rq {

    private final String action;
    private final Map<String, String> paramMap;

    public Rq(String cmd) {
        String[] cmdBits = cmd.split("\\?", 2);
        this.action = cmdBits[0].trim();
        String params = cmdBits.length > 1 ? cmdBits[1] : "";

        this.paramMap = new HashMap<>();
        for (String param : params.split("&")) {
            String[] keyValue = param.split("=", 2);
            if (keyValue.length >= 1 && !keyValue[0].trim().isEmpty()) {
                paramMap.put(keyValue[0].trim(), keyValue.length > 1 ? keyValue[1].trim() : "");
            }
        }
    }

    public String getAction() {
        return action;
    }

    public int getIntParam(String name, int defaultValue) {
        String value = paramMap.get(name);
        if (value == null || value.isEmpty()) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
}
