package com.example.demo.model;

public class City {
    private String name;
    private Long area;

    public City() {
    }

    public City(String name, Long area) {
        this.name = name;
        this.area = area;
    }

    public String getName() {
        return name;
    }

    public Long getArea() {
        return area;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setArea(Long area) {
        this.area = area;
    }
}
