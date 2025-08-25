package com.mb.app.r.dsp.util;

import lombok.extern.slf4j.Slf4j;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Optional;

/**
 * Modern date utility class using Java 8+ time API.
 * <p>
 * This utility class provides comprehensive date manipulation functionality
 * using the modern java.time API instead of legacy Date/Calendar classes.
 * All methods are thread-safe and immutable.
 * </p>
 * 
 * @author gsingh5
 * @version 2.0
 * @since 1.0
 */
@Slf4j
public final class DateUtil {

    /**
     * Default date format pattern.
     */
    public static final String DEFAULT_DATE_FORMAT = "yyyy-MM-dd";
    
    /**
     * Default timezone.
     */
    public static final String DEFAULT_TIMEZONE = "UTC";
    
    /**
     * Default date formatter.
     */
    public static final DateTimeFormatter DEFAULT_FORMATTER = DateTimeFormatter.ofPattern(DEFAULT_DATE_FORMAT);

    /**
     * Private constructor to prevent instantiation.
     */
    private DateUtil() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }

    /**
     * Gets the previous day's date formatted as string.
     * 
     * @param timezone the timezone to use for date calculation
     * @return formatted date string for previous day
     * @throws IllegalArgumentException if timezone is invalid
     */
    public static String getPreviousDate(String timezone) {
        try {
            ZoneId zoneId = ZoneId.of(Optional.ofNullable(timezone).orElse(DEFAULT_TIMEZONE));
            return LocalDate.now(zoneId)
                    .minusDays(1)
                    .format(DEFAULT_FORMATTER);
        } catch (DateTimeException e) {
            log.error("Invalid timezone: {}", timezone, e);
            throw new IllegalArgumentException("Invalid timezone: " + timezone, e);
        }
    }
    
    /**
     * Calculates start date by going back specified number of days from end date.
     * 
     * @param endDate the end date as string
     * @param noOfDaysBack number of days to go back
     * @return formatted start date string
     * @throws DateTimeParseException if endDate cannot be parsed
     * @throws IllegalArgumentException if noOfDaysBack is negative
     */
    public static String getStartDate(String endDate, int noOfDaysBack) {
        if (noOfDaysBack < 0) {
            throw new IllegalArgumentException("Number of days back cannot be negative");
        }
        
        return parseDate(endDate)
                .minusDays(noOfDaysBack - 1)
                .format(DEFAULT_FORMATTER);
    }

    /**
     * Calculates end date by adding specified number of days to start date.
     * 
     * @param startDate the start date as string
     * @param noOfDaysNext number of days to add
     * @return formatted end date string
     * @throws DateTimeParseException if startDate cannot be parsed
     * @throws IllegalArgumentException if noOfDaysNext is negative
     */
    public static String getEndDate(String startDate, int noOfDaysNext) {
        if (noOfDaysNext < 0) {
            throw new IllegalArgumentException("Number of days next cannot be negative");
        }
        
        return parseDate(startDate)
                .plusDays(noOfDaysNext)
                .format(DEFAULT_FORMATTER);
    }
    
    /**
     * Validates if the date range is valid for processing.
     * <p>
     * A valid date range must satisfy:
     * <ul>
     * <li>Both dates must be parseable</li>
     * <li>Start date must be before end date</li>
     * <li>Neither date should be current or future date</li>
     * </ul>
     * </p>
     *
     * @param startDate the start date as string
     * @param endDate the end date as string
     * @return true if date range is valid, false otherwise
     * @throws DateTimeParseException if either date cannot be parsed
     */
    public static boolean isDateValid(String startDate, String endDate) {
        try {
            LocalDate start = parseDate(startDate);
            LocalDate end = parseDate(endDate);
            LocalDate today = LocalDate.now();
            
            if (start.isAfter(end)) {
                log.error("Start date {} should be before end date {}", startDate, endDate);
                return false;
            }
            
            if (!start.isBefore(today) || !end.isBefore(today)) {
                log.error("Dates should not be current or future date. Start: {}, End: {}, Today: {}", 
                         startDate, endDate, today);
                return false;
            }
            
            return true;
        } catch (DateTimeParseException e) {
            log.error("Error parsing dates. Start: {}, End: {}", startDate, endDate, e);
            throw e;
        }
    }

    /**
     * Checks if the given date is in the future.
     *
     * @param date the LocalDate to check
     * @return true if date is after today, false otherwise
     */
    public static boolean isFutureDate(LocalDate date) {
        return date.isAfter(LocalDate.now());
    }
    
    /**
     * Checks if the given date string represents a future date.
     *
     * @param dateString the date string to check
     * @return true if date is after today, false otherwise
     * @throws DateTimeParseException if dateString cannot be parsed
     */
    public static boolean isFutureDate(String dateString) {
        return isFutureDate(parseDate(dateString));
    }

    /**
     * Checks if the given date is today's date.
     *
     * @param date the LocalDate to check
     * @return true if date is today, false otherwise
     */
    public static boolean isCurrentDate(LocalDate date) {
        return date.equals(LocalDate.now());
    }
    
    /**
     * Checks if the given date string represents today's date.
     *
     * @param dateString the date string to check
     * @return true if date is today, false otherwise
     * @throws DateTimeParseException if dateString cannot be parsed
     */
    public static boolean isCurrentDate(String dateString) {
        return isCurrentDate(parseDate(dateString));
    }
    
    /**
     * Gets the date that is N days before the given date.
     * 
     * @param currentDateString the reference date as string
     * @param days number of days to subtract (must be positive)
     * @return formatted date string N days before the given date
     * @throws DateTimeParseException if currentDateString cannot be parsed
     * @throws IllegalArgumentException if days is negative
     */
    public static String getNDaysBeforeGivenDate(String currentDateString, int days) {
        if (days < 0) {
            throw new IllegalArgumentException("Days must be positive");
        }
        
        return parseDate(currentDateString)
                .minusDays(days)
                .format(DEFAULT_FORMATTER);
    }
    
    /**
     * Gets the date that is N days after the given date.
     * 
     * @param currentDateString the reference date as string
     * @param days number of days to add (must be positive)
     * @return formatted date string N days after the given date
     * @throws DateTimeParseException if currentDateString cannot be parsed
     * @throws IllegalArgumentException if days is negative
     */
    public static String getNDaysAfterGivenDate(String currentDateString, int days) {
        if (days < 0) {
            throw new IllegalArgumentException("Days must be positive");
        }
        
        return parseDate(currentDateString)
                .plusDays(days)
                .format(DEFAULT_FORMATTER);
    }
    
    /**
     * Calculates the number of days between two dates.
     * 
     * @param startDate the start date as string
     * @param endDate the end date as string
     * @return number of days between the dates (positive if endDate is after startDate)
     * @throws DateTimeParseException if either date cannot be parsed
     */
    public static long daysBetweenTwoDates(String startDate, String endDate) {
        LocalDate start = parseDate(startDate);
        LocalDate end = parseDate(endDate);
        return ChronoUnit.DAYS.between(start, end);
    }
    
    /**
     * Checks if the first date is after the second date.
     *
     * @param date1 the first date
     * @param date2 the second date
     * @return true if date1 is after date2, false otherwise
     */
    public static boolean isAfterDay(LocalDate date1, LocalDate date2) {
        return date1.isAfter(date2);
    }
    
    /**
     * Checks if the first date string represents a date after the second date string.
     *
     * @param date1String the first date as string
     * @param date2String the second date as string
     * @return true if date1 is after date2, false otherwise
     * @throws DateTimeParseException if either date cannot be parsed
     */
    public static boolean isAfterDay(String date1String, String date2String) {
        return isAfterDay(parseDate(date1String), parseDate(date2String));
    }
    
    /**
     * Gets the first day of the previous month.
     * 
     * @param timezone the timezone to use for calculation
     * @return formatted date string for the first day of previous month
     * @throws IllegalArgumentException if timezone is invalid
     */
    public static String getStartDateOfPreviousMonth(String timezone) {
        try {
            ZoneId zoneId = ZoneId.of(Optional.ofNullable(timezone).orElse(DEFAULT_TIMEZONE));
            return LocalDate.now(zoneId)
                    .minusMonths(1)
                    .withDayOfMonth(1)
                    .format(DEFAULT_FORMATTER);
        } catch (DateTimeException e) {
            log.error("Invalid timezone: {}", timezone, e);
            throw new IllegalArgumentException("Invalid timezone: " + timezone, e);
        }
    }
    
    /**
     * Gets the last day of the previous month.
     * 
     * @param timezone the timezone to use for calculation
     * @return formatted date string for the last day of previous month
     * @throws IllegalArgumentException if timezone is invalid
     */
    public static String getLastDateOfPreviousMonth(String timezone) {
        try {
            ZoneId zoneId = ZoneId.of(Optional.ofNullable(timezone).orElse(DEFAULT_TIMEZONE));
            YearMonth previousMonth = YearMonth.now(zoneId).minusMonths(1);
            return previousMonth.atEndOfMonth().format(DEFAULT_FORMATTER);
        } catch (DateTimeException e) {
            log.error("Invalid timezone: {}", timezone, e);
            throw new IllegalArgumentException("Invalid timezone: " + timezone, e);
        }
    }
    
    /**
     * Parses a date string using the default formatter.
     * 
     * @param dateString the date string to parse
     * @return LocalDate object
     * @throws DateTimeParseException if the string cannot be parsed
     */
    private static LocalDate parseDate(String dateString) {
        if (dateString == null || dateString.trim().isEmpty()) {
            throw new IllegalArgumentException("Date string cannot be null or empty");
        }
        return LocalDate.parse(dateString.trim(), DEFAULT_FORMATTER);
    }
    
    /**
     * Gets the current date in the specified timezone.
     * 
     * @param timezone the timezone to use
     * @return formatted current date string
     * @throws IllegalArgumentException if timezone is invalid
     */
    public static String getCurrentDate(String timezone) {
        try {
            ZoneId zoneId = ZoneId.of(Optional.ofNullable(timezone).orElse(DEFAULT_TIMEZONE));
            return LocalDate.now(zoneId).format(DEFAULT_FORMATTER);
        } catch (DateTimeException e) {
            log.error("Invalid timezone: {}", timezone, e);
            throw new IllegalArgumentException("Invalid timezone: " + timezone, e);
        }
    }
    
    /**
     * Formats a LocalDate using a custom pattern.
     * 
     * @param date the date to format
     * @param pattern the pattern to use for formatting
     * @return formatted date string
     * @throws IllegalArgumentException if pattern is invalid
     */
    public static String formatDate(LocalDate date, String pattern) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
            return date.format(formatter);
        } catch (IllegalArgumentException e) {
            log.error("Invalid date pattern: {}", pattern, e);
            throw new IllegalArgumentException("Invalid date pattern: " + pattern, e);
        }
    }
}
