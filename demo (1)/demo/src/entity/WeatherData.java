package com.example.weather.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "weather_data", indexes = {
        @Index(name = "idx_date", columnList = "recordDate"),
        @Index(name = "idx_month", columnList = "month"),
        @Index(name = "idx_year", columnList = "year")
})
public class WeatherData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate recordDate;

    
    @Column(nullable = false)
    private int year;

    
    @Column(nullable = false)
    private int month;

    @Column(nullable = false)
    private String weatherCondition;

    
    @Column(nullable = false)
    private Double temperature;


    @Column(nullable = false)
    private Double humidity;

    
    @Column(nullable = false)
    private Double pressure;

    
    private Double heatIndex;

    
    public WeatherData() {}

    public WeatherData(LocalDate recordDate, int year, int month,
                       String weatherCondition, Double temperature,
                       Double humidity, Double pressure, Double heatIndex) {
        this.recordDate = recordDate;
        this.year = year;
        this.month = month;
        this.weatherCondition = weatherCondition;
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        this.heatIndex = heatIndex;
    }

    
    public Long getId() {
        return id;
    }

    public LocalDate getRecordDate() {
        return recordDate;
    }

    public void setRecordDate(LocalDate recordDate) {
        this.recordDate = recordDate;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public String getWeatherCondition() {
        return weatherCondition;
    }

    public void setWeatherCondition(String weatherCondition) {
        this.weatherCondition = weatherCondition;
    }

    public Double getTemperature() {
        return temperature;
    }

    public void setTemperature(Double temperature) {
        this.temperature = temperature;
    }

    public Double getHumidity() {
        return humidity;
    }

    public void setHumidity(Double humidity) {
        this.humidity = humidity;
    }

    public Double getPressure() {
        return pressure;
    }

    public void setPressure(Double pressure) {
        this.pressure = pressure;
    }

    public Double getHeatIndex() {
        return heatIndex;
    }

    public void setHeatIndex(Double heatIndex) {
        this.heatIndex = heatIndex;
    }
}