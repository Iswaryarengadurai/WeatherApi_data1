package com.example.demo.service;

import com.example.demo.model.weather;
import com.example.demo.repository.WeatherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class WeatherService {
    @Autowired
    private WeatherRepository weatherRepository;

    public List<weather> getWeatherByDate(LocalDate date) {
        return weatherRepository.findByDate(date);
    }

        public List<weather> getWeatherByMonthAndYear(int month, int year) {
            return weatherRepository.findByMonthAndYear(month, year);
    }

    public List<Object[]> getTemperatureStatsByMonthAndYear(int month, int year) {
        return weatherRepository.findTemperatureStatsByMonthAndYear(month, year);
    }

        public void saveAll(@org.springframework.lang.NonNull List<weather> weatherList) {
            weatherRepository.saveAll(weatherList);
    }
}
