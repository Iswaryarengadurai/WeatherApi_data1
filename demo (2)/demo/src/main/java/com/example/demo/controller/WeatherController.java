package com.example.demo.controller;

import com.example.demo.model.weather;
import com.example.demo.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {
    @Autowired
    private WeatherService weatherService;

    @GetMapping("/date/{date}")
    public List<weather> getWeatherByDate(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return weatherService.getWeatherByDate(date);
    }

    @GetMapping("/month/{year}/{month}")
    public List<weather> getWeatherByMonthAndYear(@PathVariable int year, @PathVariable int month) {
        return weatherService.getWeatherByMonthAndYear(month, year);
    }

    @GetMapping("/stats/{year}/{month}")
    public List<Object[]> getTemperatureStatsByMonthAndYear(@PathVariable int year, @PathVariable int month) {
        return weatherService.getTemperatureStatsByMonthAndYear(month, year);
    }
}
