package com.example.demo.controller;

import com.example.demo.model.City;
import com.example.demo.model.Country;
import com.example.demo.model.Flag;
import com.github.javafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.*;

@Controller
@RequestMapping("/country")
public class CountryController {
    @Autowired
    private Faker fakerData;


    @GetMapping("/all")
    public String getAll(Model model) {
        Set<Country> countries = new HashSet<>();
        Random rand = new Random();

        int countriesCount = rand.nextInt(2) + 4;
        for (int i = 0; i < countriesCount; i++) {

            Set<City> cities = new HashSet<>();
            int citiesCount = rand.nextInt(3) + 3;
            for (int j = 0; j < citiesCount; j++) {
                cities.add(new City(
                        fakerData.address().city(),
                        fakerData.number().numberBetween(1L, 300_000L)));
            }

            int flagLinesCount = rand.nextInt(4) + 2;
            Map<String,Integer> colors = new HashMap<>();
            int used = 0; //сколько процентов уже распределили по полосам
            for (int l = 1; l <= flagLinesCount; l++) {
                int proc = 0;
                int max = 0;
                if (l == flagLinesCount){
                    proc = 10 - used; //все, что осталось
                } else {
                    //10 это как бы 100%, берем рандомно проценты на следующую полосу так,
                    //чтобы всегда оставалось хотя бы по 10% на каждую полосу
                    max = 10 - used - (flagLinesCount - l);
                    proc = rand.nextInt(max) + 1;
                }
                String color = fakerData.color().name();
                if (colors.containsKey(color)) { //если вдруг random уже возвращал такой цвет
                    colors.put(color, colors.get(color) + proc * 10);
                } else {
                    colors.put(color, proc * 10);
                }
                used += proc;
            }

            countries.add(new Country(
                    fakerData.country().name(),
                    fakerData.number().numberBetween(1_000_000L, 1_500_000_000L),
                    cities,
                    new Flag(colors)));

        }
        model.addAttribute("countries", countries);

        return "home";
    }
}
