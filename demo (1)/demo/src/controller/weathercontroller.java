package com.example.weather.controller;

import com.example.weather.entity.WeatherData;
import com.example.weather.repository.MonthlyTemperatureStats;
import com.example.weather.service.WeatherService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    
    @GetMapping("/date")
    public List<WeatherData> getWeatherByDate(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date) {
        return weatherService.getWeatherByDate(date);
    }

    
    @GetMapping("/month")
    public List<WeatherData> getWeatherByMonth(
            @RequestParam int month) {
        return weatherService.getWeatherByMonth(month);
    }

    
    @GetMapping("/month-year")
    public List<WeatherData> getWeatherByMonthAndYear(
            @RequestParam int month,
            @RequestParam int year) {
        return weatherService.getWeatherByMonthAndYear(month, year);
    }

    
    @GetMapping("/temperature-stats")
    public Map<String, Double> getTemperatureStats(@RequestParam int month) {

        Map<String, Double> stats = new HashMap<>();

        stats.put("maxTemperature", weatherService.getMaxTemperature(month));
        stats.put("minTemperature", weatherService.getMinTemperature(month));
        stats.put("medianTemperature", weatherService.getMedianTemperature(month));

        return stats;
    }

        @GetMapping("/monthly-summary")
    public List<MonthlyTemperatureStats> getMonthlySummary() {
        return weatherService.getMonthlyTemperatureStats();
    }
}