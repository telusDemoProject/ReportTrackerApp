package com.mb.app.r.dsp.dto;

import com.mb.app.r.dsp.beans.WeatherMetrics;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("WeatherResponseDTO Tests")
@Execution(ExecutionMode.CONCURRENT)
class WeatherResponseDTOTest {

    private WeatherMetrics mockMetrics;
    private ForecastSummaryDTO mockForecast;
    private List<ForecastSummaryDTO> mockForecasts;

    @BeforeEach
    void setUp() {
        mockMetrics = WeatherMetrics.builder()
                .temperature(25.0)
                .description("Clear sky")
                .build();
        
        mockForecast = ForecastSummaryDTO.builder()
                .date("2023-01-02")
                .maxTemp(28.0)
                .minTemp(18.0)
                .build();
        
        mockForecasts = List.of(mockForecast);
    }

    @Nested
    @DisplayName("Builder and Basic Operations")
    class BuilderTests {
        
        @Test
        @DisplayName("Should create instance with builder pattern")
        void shouldCreateInstanceWithBuilder() {
            WeatherResponseDTO dto = WeatherResponseDTO.builder()
                    .city("London")
                    .date("2023-01-01")
                    .current(mockMetrics)
                    .forecast(mockForecasts)
                    .build();

            assertThat(dto.getCity()).isEqualTo("London");
            assertThat(dto.getDate()).isEqualTo("2023-01-01");
            assertThat(dto.getCurrent()).isEqualTo(mockMetrics);
            assertThat(dto.getForecast()).isEqualTo(mockForecasts);
        }
    }
    
    @Nested
    @DisplayName("Optional Methods Tests")
    class OptionalMethodsTests {
        
        @Test
        @DisplayName("Should return present Optional for valid city")
        void shouldReturnPresentOptionalForValidCity() {
            WeatherResponseDTO dto = WeatherResponseDTO.builder()
                    .city("Paris")
                    .build();
            
            assertThat(dto.getCityOptional()).isPresent();
            assertThat(dto.getCityOptional().get()).isEqualTo("Paris");
        }
        
        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {"   ", "\t"})
        @DisplayName("Should return empty Optional for invalid city")
        void shouldReturnEmptyOptionalForInvalidCity(String invalidCity) {
            WeatherResponseDTO dto = WeatherResponseDTO.builder()
                    .city(invalidCity)
                    .build();
            
            assertThat(dto.getCityOptional()).isEmpty();
        }
        
        @Test
        @DisplayName("Should return present Optional for valid current weather")
        void shouldReturnPresentOptionalForValidCurrentWeather() {
            WeatherResponseDTO dto = WeatherResponseDTO.builder()
                    .current(mockMetrics)
                    .build();
            
            assertThat(dto.getCurrentOptional()).isPresent();
            assertThat(dto.getCurrentOptional().get()).isEqualTo(mockMetrics);
        }
    }
    
    @Nested
    @DisplayName("Date Parsing Tests")
    class DateParsingTests {
        
        @Test
        @DisplayName("Should parse valid date string to LocalDate")
        void shouldParseValidDateStringToLocalDate() {
            WeatherResponseDTO dto = WeatherResponseDTO.builder()
                    .date("2023-12-25")
                    .build();
            
            assertThat(dto.getDateAsLocalDate()).isPresent();
            assertThat(dto.getDateAsLocalDate().get()).isEqualTo(LocalDate.of(2023, 12, 25));
        }
        
        @Test
        @DisplayName("Should return empty Optional for invalid date")
        void shouldReturnEmptyOptionalForInvalidDate() {
            WeatherResponseDTO dto = WeatherResponseDTO.builder()
                    .date("invalid-date")
                    .build();
            
            assertThat(dto.getDateAsLocalDate()).isEmpty();
        }
    }
    
    @Nested
    @DisplayName("Forecast Operations Tests")
    class ForecastOperationsTests {
        
        @Test
        @DisplayName("Should return forecast stream")
        void shouldReturnForecastStream() {
            WeatherResponseDTO dto = WeatherResponseDTO.builder()
                    .forecast(mockForecasts)
                    .build();
            
            assertThat(dto.getForecastStream().count()).isEqualTo(1);
            assertThat(dto.getForecastStream().findFirst()).isPresent();
        }
        
        @Test
        @DisplayName("Should return correct forecast days count")
        void shouldReturnCorrectForecastDaysCount() {
            WeatherResponseDTO dto = WeatherResponseDTO.builder()
                    .forecast(mockForecasts)
                    .build();
            
            assertThat(dto.getForecastDaysCount()).isEqualTo(1);
        }
        
        @Test
        @DisplayName("Should return zero count for null forecast")
        void shouldReturnZeroCountForNullForecast() {
            WeatherResponseDTO dto = WeatherResponseDTO.builder()
                    .forecast(null)
                    .build();
            
            assertThat(dto.getForecastDaysCount()).isEqualTo(0);
        }
    }
    
    @Nested
    @DisplayName("Validation Tests")
    class ValidationTests {
        
        @Test
        @DisplayName("Should validate complete weather response")
        void shouldValidateCompleteWeatherResponse() {
            WeatherResponseDTO dto = WeatherResponseDTO.builder()
                    .city("London")
                    .date("2023-01-01")
                    .current(mockMetrics)
                    .build();
            
            assertThat(dto.isValid()).isTrue();
        }
        
        @Test
        @DisplayName("Should invalidate incomplete weather response")
        void shouldInvalidateIncompleteWeatherResponse() {
            WeatherResponseDTO dto = WeatherResponseDTO.builder()
                    .city("London")
                    .build();
            
            assertThat(dto.isValid()).isFalse();
        }
    }
    
    @Test
    @DisplayName("Should generate formatted summary")
    void shouldGenerateFormattedSummary() {
        WeatherResponseDTO dto = WeatherResponseDTO.builder()
                .city("London")
                .date("2023-01-01")
                .current(mockMetrics)
                .build();
        
        String summary = dto.getSummary();
        assertThat(summary).contains("London");
        assertThat(summary).contains("2023-01-01");
        assertThat(summary).contains("Clear sky");
    }
}