package com.mb.app.r.dsp.dto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("ForecastSummaryDTO Tests")
@Execution(ExecutionMode.CONCURRENT)
class ForecastSummaryDTOTest {

    @Nested
    @DisplayName("Builder and Basic Operations")
    class BuilderTests {
        
        @Test
        @DisplayName("Should create instance with builder pattern")
        void shouldCreateInstanceWithBuilder() {
            ForecastSummaryDTO dto = ForecastSummaryDTO.builder()
                    .date("2023-01-01")
                    .maxTemp(28.0)
                    .minTemp(15.0)
                    .avgHumidity(65.0)
                    .build();

            assertThat(dto.getDate()).isEqualTo("2023-01-01");
            assertThat(dto.getMaxTemp()).isEqualTo(28.0);
            assertThat(dto.getMinTemp()).isEqualTo(15.0);
            assertThat(dto.getAvgHumidity()).isEqualTo(65.0);
        }
    }
    
    @Nested
    @DisplayName("Date Parsing Tests")
    class DateParsingTests {
        
        @Test
        @DisplayName("Should parse valid date string to LocalDate")
        void shouldParseValidDateStringToLocalDate() {
            ForecastSummaryDTO dto = ForecastSummaryDTO.builder()
                    .date("2023-12-25")
                    .build();
            
            assertThat(dto.getDateAsLocalDate()).isPresent();
            assertThat(dto.getDateAsLocalDate().get()).isEqualTo(LocalDate.of(2023, 12, 25));
        }
        
        @Test
        @DisplayName("Should return empty Optional for invalid date")
        void shouldReturnEmptyOptionalForInvalidDate() {
            ForecastSummaryDTO dto = ForecastSummaryDTO.builder()
                    .date("invalid-date")
                    .build();
            
            assertThat(dto.getDateAsLocalDate()).isEmpty();
        }
    }
    
    @Nested
    @DisplayName("Temperature Calculations")
    class TemperatureCalculationTests {
        
        @Test
        @DisplayName("Should calculate temperature range correctly")
        void shouldCalculateTemperatureRangeCorrectly() {
            ForecastSummaryDTO dto = ForecastSummaryDTO.builder()
                    .maxTemp(30.0)
                    .minTemp(20.0)
                    .build();
            
            assertThat(dto.getTemperatureRange()).isEqualTo(10.0);
        }
        
        @Test
        @DisplayName("Should calculate average temperature correctly")
        void shouldCalculateAverageTemperatureCorrectly() {
            ForecastSummaryDTO dto = ForecastSummaryDTO.builder()
                    .maxTemp(30.0)
                    .minTemp(20.0)
                    .build();
            
            assertThat(dto.getAverageTemperature()).isEqualTo(25.0);
        }
    }
    
    @Nested
    @DisplayName("Validation Tests")
    class ValidationTests {
        
        @Test
        @DisplayName("Should validate correct forecast data")
        void shouldValidateCorrectForecastData() {
            ForecastSummaryDTO dto = ForecastSummaryDTO.builder()
                    .date("2023-01-01")
                    .maxTemp(25.0)
                    .minTemp(15.0)
                    .avgHumidity(60.0)
                    .build();
            
            assertThat(dto.isValid()).isTrue();
        }
        
        @Test
        @DisplayName("Should invalidate incorrect temperature range")
        void shouldInvalidateIncorrectTemperatureRange() {
            ForecastSummaryDTO dto = ForecastSummaryDTO.builder()
                    .date("2023-01-01")
                    .maxTemp(15.0)
                    .minTemp(25.0)
                    .avgHumidity(60.0)
                    .build();
            
            assertThat(dto.isValid()).isFalse();
        }
    }
    
    @Nested
    @DisplayName("Comfort Level Tests")
    class ComfortLevelTests {
        
        @ParameterizedTest
        @CsvSource({
            "5, 50, Cold",
            "15, 50, Cool",
            "22, 60, Comfortable",
            "27, 50, Warm",
            "35, 50, Hot"
        })
        @DisplayName("Should determine comfort level correctly")
        void shouldDetermineComfortLevelCorrectly(double avgTemp, double humidity, String expectedComfort) {
            double maxTemp = avgTemp + 5;
            double minTemp = avgTemp - 5;
            
            ForecastSummaryDTO dto = ForecastSummaryDTO.builder()
                    .maxTemp(maxTemp)
                    .minTemp(minTemp)
                    .avgHumidity(humidity)
                    .build();
            
            assertThat(dto.getComfortLevel()).isEqualTo(expectedComfort);
        }
    }
    
    @Test
    @DisplayName("Should generate formatted summary")
    void shouldGenerateFormattedSummary() {
        ForecastSummaryDTO dto = ForecastSummaryDTO.builder()
                .date("2023-01-01")
                .maxTemp(25.0)
                .minTemp(15.0)
                .avgHumidity(60.0)
                .build();
        
        String summary = dto.getSummary();
        assertThat(summary).contains("2023-01-01");
        assertThat(summary).contains("15.0°-25.0°C");
        assertThat(summary).contains("60%");
    }
}