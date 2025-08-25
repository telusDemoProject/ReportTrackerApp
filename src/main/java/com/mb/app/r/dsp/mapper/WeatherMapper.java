package com.mb.app.r.dsp.mapper;


import com.fasterxml.jackson.databind.JsonNode;
import com.mb.app.r.dsp.beans.WeatherMetrics;
import com.mb.app.r.dsp.dto.ForecastSummaryDTO;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class WeatherMapper {
    public WeatherMetrics toWeatherMetrics(JsonNode currentNode, JsonNode aqiNode) {
        JsonNode data = currentNode.get("data").get(0);
        JsonNode aqi = aqiNode.get("data").get(0);

        WeatherMetrics metrics = new WeatherMetrics();
        metrics.setTemperature(data.get("temp").asDouble());
        metrics.setHumidity(data.get("rh").asDouble());
        metrics.setWindSpeed(data.get("wind_spd").asDouble());
        metrics.setDescription(data.get("weather").get("description").asText());
        metrics.setAqi(aqi.get("aqi").asDouble());
        return metrics;
    }

    public List<ForecastSummaryDTO> toForecastList(JsonNode forecastNode) {
        List<ForecastSummaryDTO> list = new ArrayList<ForecastSummaryDTO>();
        for (JsonNode node : forecastNode.get("data")) {
            ForecastSummaryDTO dto = new ForecastSummaryDTO();
            dto.setDate(node.get("datetime").asText());
            dto.setMaxTemp(node.get("max_temp").asDouble());
            dto.setMinTemp(node.get("min_temp").asDouble());
            dto.setAvgHumidity(node.get("rh").asDouble());
            list.add(dto);
        }
        return list;
    }
}