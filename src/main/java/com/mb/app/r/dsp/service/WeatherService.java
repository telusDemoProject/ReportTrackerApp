package com.mb.app.r.dsp.service;

import com.mb.app.r.dsp.dto.WeatherResponseDTO;
import org.springframework.stereotype.Service;


public interface WeatherService {
    public WeatherResponseDTO getWeather(String city);
}
