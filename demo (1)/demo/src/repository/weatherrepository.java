package com.example.weather.repository;

import com.example.weather.entity.WeatherData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface WeatherRepository extends JpaRepository<WeatherData, Long> {

    
    List<WeatherData> findByRecordDate(LocalDate recordDate);

   
    List<WeatherData> findByMonth(int month);

   
    List<WeatherData> findByMonthAndYear(int month, int year);

    
    @Query("SELECT MAX(w.temperature) FROM WeatherData w WHERE w.month = :month")
    Double getMaxTemperatureByMonth(@Param("month") int month);

    
    @Query("SELECT MIN(w.temperature) FROM WeatherData w WHERE w.month = :month")
    Double getMinTemperatureByMonth(@Param("month") int month);

    
    @Query("SELECT w.month as month, MAX(w.temperature) as maxTemp, MIN(w.temperature) as minTemp " +
           "FROM WeatherData w GROUP BY w.month ORDER BY w.month")
    List<MonthlyTemperatureStats> getMonthlyTemperatureStats();

}