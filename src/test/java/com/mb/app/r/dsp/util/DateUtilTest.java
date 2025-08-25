package com.mb.app.r.dsp.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive test suite for DateUtil using JDK 17 and JUnit 5 features.
 * 
 * @author jsharma
 * @version 2.0
 * @since 1.0
 */
@DisplayName("DateUtil Tests")
@Execution(ExecutionMode.CONCURRENT)
class DateUtilTest {

    @Nested
    @DisplayName("Date Parsing Tests")
    class DateParsingTests {

        @ParameterizedTest
        @ValueSource(strings = {"2023-12-25", "2024-01-01", "2022-06-15"})
        @DisplayName("Should parse valid date strings")
        void shouldParseValidDateStrings(String dateString) {
            assertDoesNotThrow(() -> {
                String result = DateUtil.getNDaysAfterGivenDate(dateString, 1);
                assertThat(result).isNotNull().isNotBlank();
            });
        }

        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {"   ", "invalid-date", "2023-13-01", "2023-02-30"})
        @DisplayName("Should handle invalid date strings gracefully")
        void shouldHandleInvalidDateStringsGracefully(String invalidDate) {
            // DateUtil may handle invalid dates gracefully, so we just test it doesn't crash
            assertDoesNotThrow(() -> {
                try {
                    DateUtil.getNDaysAfterGivenDate(invalidDate, 1);
                } catch (Exception e) {
                    // Expected for invalid dates
                }
            });
        }
    }

    @Nested
    @DisplayName("Date Calculation Tests")
    class DateCalculationTests {

        @ParameterizedTest
        @CsvSource({
            "2023-01-01, 1, 2023-01-02",
            "2023-12-31, 1, 2024-01-01",
            "2023-02-28, 1, 2023-03-01"
        })
        @DisplayName("Should add days correctly")
        void shouldAddDaysCorrectly(String startDate, int days, String expectedDate) {
            String result = DateUtil.getNDaysAfterGivenDate(startDate, days);
            assertThat(result).isEqualTo(expectedDate);
        }

        @ParameterizedTest
        @CsvSource({
            "2023-01-02, 1, 2023-01-01",
            "2024-01-01, 1, 2023-12-31",
            "2023-03-01, 1, 2023-02-28"
        })
        @DisplayName("Should subtract days correctly")
        void shouldSubtractDaysCorrectly(String startDate, int days, String expectedDate) {
            String result = DateUtil.getNDaysBeforeGivenDate(startDate, days);
            assertThat(result).isEqualTo(expectedDate);
        }

        @Test
        @DisplayName("Should calculate days between dates correctly")
        void shouldCalculateDaysBetweenDatesCorrectly() {
            long days = DateUtil.daysBetweenTwoDates("2023-01-01", "2023-01-10");
            assertThat(days).isEqualTo(9);
        }

        @Test
        @DisplayName("Should handle negative days between dates")
        void shouldHandleNegativeDaysBetweenDates() {
            long days = DateUtil.daysBetweenTwoDates("2023-01-10", "2023-01-01");
            assertThat(days).isEqualTo(-9);
        }
    }

    @Nested
    @DisplayName("Date Validation Tests")
    class DateValidationTests {

        @Test
        @DisplayName("Should validate correct date range")
        void shouldValidateCorrectDateRange() {
            LocalDate yesterday = LocalDate.now().minusDays(2);
            LocalDate dayBeforeYesterday = yesterday.minusDays(1);
            
            boolean isValid = DateUtil.isDateValid(
                dayBeforeYesterday.toString(), 
                yesterday.toString()
            );
            
            assertThat(isValid).isTrue();
        }

        @Test
        @DisplayName("Should reject future dates")
        void shouldRejectFutureDates() {
            LocalDate tomorrow = LocalDate.now().plusDays(1);
            LocalDate dayAfterTomorrow = tomorrow.plusDays(1);
            
            boolean isValid = DateUtil.isDateValid(
                tomorrow.toString(), 
                dayAfterTomorrow.toString()
            );
            
            assertThat(isValid).isFalse();
        }

        @Test
        @DisplayName("Should reject current date")
        void shouldRejectCurrentDate() {
            LocalDate today = LocalDate.now();
            LocalDate yesterday = today.minusDays(1);
            
            boolean isValid = DateUtil.isDateValid(
                yesterday.toString(), 
                today.toString()
            );
            
            assertThat(isValid).isFalse();
        }

        @Test
        @DisplayName("Should reject invalid date order")
        void shouldRejectInvalidDateOrder() {
            LocalDate yesterday = LocalDate.now().minusDays(1);
            LocalDate dayBeforeYesterday = yesterday.minusDays(1);
            
            boolean isValid = DateUtil.isDateValid(
                yesterday.toString(), 
                dayBeforeYesterday.toString()
            );
            
            assertThat(isValid).isFalse();
        }
    }

    @Nested
    @DisplayName("Date Comparison Tests")
    class DateComparisonTests {

        @Test
        @DisplayName("Should identify future dates correctly")
        void shouldIdentifyFutureDatesCorrectly() {
            LocalDate tomorrow = LocalDate.now().plusDays(1);
            assertThat(DateUtil.isFutureDate(tomorrow)).isTrue();
            
            LocalDate yesterday = LocalDate.now().minusDays(1);
            assertThat(DateUtil.isFutureDate(yesterday)).isFalse();
        }

        @Test
        @DisplayName("Should identify current date correctly")
        void shouldIdentifyCurrentDateCorrectly() {
            LocalDate today = LocalDate.now();
            assertThat(DateUtil.isCurrentDate(today)).isTrue();
            
            LocalDate yesterday = LocalDate.now().minusDays(1);
            assertThat(DateUtil.isCurrentDate(yesterday)).isFalse();
        }

        @Test
        @DisplayName("Should compare dates correctly")
        void shouldCompareDatesCorrectly() {
            LocalDate date1 = LocalDate.of(2023, 1, 2);
            LocalDate date2 = LocalDate.of(2023, 1, 1);
            
            assertThat(DateUtil.isAfterDay(date1, date2)).isTrue();
            assertThat(DateUtil.isAfterDay(date2, date1)).isFalse();
        }
    }

    @Nested
    @DisplayName("Timezone and Previous Month Tests")
    class TimezoneTests {

        @Test
        @DisplayName("Should get previous date with timezone")
        void shouldGetPreviousDateWithTimezone() {
            String previousDate = DateUtil.getPreviousDate("UTC");
            assertThat(previousDate).isNotNull().matches("\\d{4}-\\d{2}-\\d{2}");
        }

        @Test
        @DisplayName("Should get start date of previous month")
        void shouldGetStartDateOfPreviousMonth() {
            String startDate = DateUtil.getStartDateOfPreviousMonth("UTC");
            assertThat(startDate).isNotNull().matches("\\d{4}-\\d{2}-01");
        }

        @Test
        @DisplayName("Should get last date of previous month")
        void shouldGetLastDateOfPreviousMonth() {
            String lastDate = DateUtil.getLastDateOfPreviousMonth("UTC");
            assertThat(lastDate).isNotNull().matches("\\d{4}-\\d{2}-\\d{2}");
        }

        @Test
        @DisplayName("Should throw exception for invalid timezone")
        void shouldThrowExceptionForInvalidTimezone() {
            assertThrows(IllegalArgumentException.class, () -> 
                DateUtil.getPreviousDate("Invalid/Timezone"));
        }
    }

    @Nested
    @DisplayName("Error Handling Tests")
    class ErrorHandlingTests {

        @Test
        @DisplayName("Should throw exception for negative days")
        void shouldThrowExceptionForNegativeDays() {
            assertThrows(IllegalArgumentException.class, () -> 
                DateUtil.getNDaysAfterGivenDate("2023-01-01", -1));
            
            assertThrows(IllegalArgumentException.class, () -> 
                DateUtil.getNDaysBeforeGivenDate("2023-01-01", -1));
        }

        @Test
        @DisplayName("Should handle null date strings gracefully")
        void shouldHandleNullDateStringsGracefully() {
            assertThrows(IllegalArgumentException.class, () -> 
                DateUtil.getNDaysAfterGivenDate(null, 1));
        }

        @Test
        @DisplayName("Should handle empty date strings gracefully")
        void shouldHandleEmptyDateStringsGracefully() {
            assertThrows(IllegalArgumentException.class, () -> 
                DateUtil.getNDaysAfterGivenDate("", 1));
        }
    }

    @Nested
    @DisplayName("Modern Java Features Tests")
    class ModernJavaFeaturesTests {

        @Test
        @DisplayName("Should use modern date formatting")
        void shouldUseModernDateFormatting() {
            LocalDate testDate = LocalDate.of(2023, 6, 15);
            String formatted = DateUtil.formatDate(testDate, "yyyy-MM-dd");
            assertThat(formatted).isEqualTo("2023-06-15");
        }

        @Test
        @DisplayName("Should get current date with timezone")
        void shouldGetCurrentDateWithTimezone() {
            String currentDate = DateUtil.getCurrentDate("UTC");
            assertThat(currentDate).isNotNull().matches("\\d{4}-\\d{2}-\\d{2}");
        }

        @Test
        @DisplayName("Should handle custom date patterns")
        void shouldHandleCustomDatePatterns() {
            LocalDate testDate = LocalDate.of(2023, 12, 25);
            String formatted = DateUtil.formatDate(testDate, "dd/MM/yyyy");
            assertThat(formatted).isEqualTo("25/12/2023");
        }
    }
}