package com.example.demo.model;

import java.util.Set;

public class Country {
    private String name;
    private Long population;
    private Set<City> cities;
    private Flag flag;

    public Country() {
    }

    public Country(String name, Long population, Set<City> cities, Flag flag) {
        this.name = name;
        this.population = population;
        this.cities = cities;
        this.flag = flag;
    }

    public String getName() {
        return name;
    }

    public Long getPopulation() {
        return population;
    }

    public Set<City> getCities() {
        return cities;
    }

    public Flag getFlag() {
        return flag;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPopulation(Long population) {
        this.population = population;
    }

    public void setCities(Set<City> cities) {
        this.cities = cities;
    }

    public void setFlag(Flag flag) {
        this.flag = flag;
    }
}
