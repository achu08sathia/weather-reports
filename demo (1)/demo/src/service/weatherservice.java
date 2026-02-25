package com.example.weather.service;

import com.example.weather.entity.WeatherData;
import com.example.weather.repository.MonthlyTemperatureStats;
import com.example.weather.repository.WeatherRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class WeatherService {

    private final WeatherRepository weatherRepository;

    public WeatherService(WeatherRepository weatherRepository) {
        this.weatherRepository = weatherRepository;
    }

    
    public List<WeatherData> getWeatherByDate(LocalDate date) {
        return weatherRepository.findByRecordDate(date);
    }

    
    public List<WeatherData> getWeatherByMonth(int month) {
        return weatherRepository.findByMonth(month);
    }

    
    public List<WeatherData> getWeatherByMonthAndYear(int month, int year) {
        return weatherRepository.findByMonthAndYear(month, year);
    }

    
    public Double getMaxTemperature(int month) {
        return weatherRepository.getMaxTemperatureByMonth(month);
    }

    
    public Double getMinTemperature(int month) {
        return weatherRepository.getMinTemperatureByMonth(month);
    }

    public Double getMedianTemperature(int month) {

        List<Double> temperatures = weatherRepository.findByMonth(month)
                .stream()
                .map(WeatherData::getTemperature)
                .sorted()
                .collect(Collectors.toList());

        if (temperatures.isEmpty()) {
            return null;
        }

        int size = temperatures.size();

        if (size % 2 == 0) {
            return (temperatures.get(size / 2 - 1) + temperatures.get(size / 2)) / 2.0;
        } else {
            return temperatures.get(size / 2);
        }
    }

    public List<MonthlyTemperatureStats> getMonthlyTemperatureStats() {
        return weatherRepository.getMonthlyTemperatureStats();
    }
}