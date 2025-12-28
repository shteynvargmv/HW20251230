package com.example.demo.model;

import java.util.HashMap;
import java.util.Map;

public class Flag {
    private Map<String,Integer> colors;

    public Flag() {
        this.colors = new HashMap<>();
    }

    public Flag(Map<String, Integer> colors) {
        this.colors = colors;
    }

    public Map<String, Integer> getColors() {
        return colors;
    }

    public void setColors(Map<String, Integer> colors) {
        this.colors = colors;
    }
}
