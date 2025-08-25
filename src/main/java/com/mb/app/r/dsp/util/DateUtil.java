package com.mb.app.r.dsp.util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

import lombok.extern.slf4j.Slf4j;

import com.mb.app.r.dsp.constant.ApplicationConstant;

/**
 * DateUtility is a Utility class provides functionality for all Date related
 * work
 * 
 * @author gsingh5
 *
 */
@Slf4j
public class DateUtil {

    private DateUtil() {

    }

    /**
     * Method is used to get the formatted previous day's date
     * 
     * @param timezone
     * 
     * @return String formatted date
     * 
     */
    /**
     * Gets the previous day's date in the given timezone.
     *
     * @param timezone the timezone ID
     * @return formatted date string
     */
    public static String getPreviousDate(String timezone) {
        ZoneId zoneId = ZoneId.of(timezone);
        LocalDate previousDate = LocalDate.now(zoneId).minusDays(1);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(ApplicationConstant.DATE_FORMAT);
        return previousDate.format(formatter);
    }
    
    /**
     * Method is used to get the back date by passing number of days
     * 
     * @param endDate
     *            End date
     * @param noOfDaysBack
     *            number of days back to get the back date
     * 
     * @return String formatted date
     * 
     */
    /**
     * Gets the start date by subtracting days from the end date.
     *
     * @param endDate      the end date string
     * @param noOfDaysBack number of days to subtract
     * @return formatted start date string
     */
    public static String getStartDate(String endDate, int noOfDaysBack) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(ApplicationConstant.DATE_FORMAT);
        LocalDate end = LocalDate.parse(endDate.trim(), formatter);
        LocalDate start = end.minusDays(noOfDaysBack - 1);
        return start.format(formatter);
    }

    /**
	 * Method is used to get the future date by passing number of days
	 * 
	 * @param startDate    Start date
	 * @param noOfDaysBack number of days back to get the back date
	 * 
	 * @return String formatted date
	 * 
	 */
    /**
     * Gets the end date by adding days to the start date.
     *
     * @param startDate     the start date string
     * @param noOfDaysNext  number of days to add
     * @return formatted end date string
     */
    public static String getEndDate(String startDate, int noOfDaysNext) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(ApplicationConstant.DATE_FORMAT);
        LocalDate start = LocalDate.parse(startDate.trim(), formatter);
        LocalDate end = start.plusDays(noOfDaysNext);
        return end.format(formatter);
    }
    
    /**
     * Method is used to check if date is valid or not
     *
     * @param sDate
     *            Start Date
     * @param eDate
     *            End Date
     * 
     * @return boolean true if date is valid false if date is not valid
     * @throws ParseException
     * 
     */
    /**
     * Checks if the date range is valid (not current/future, and end after start).
     *
     * @param sDate start date string
     * @param eDate end date string
     * @return true if valid, false otherwise
     */
    public static boolean isDateValid(String sDate, String eDate) {
        boolean isValid = true;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(ApplicationConstant.DATE_FORMAT);
        LocalDate dateStart = LocalDate.parse(sDate, formatter);
        LocalDate dateEnd = LocalDate.parse(eDate, formatter);
        if (isFutureDate(dateStart) || isFutureDate(dateEnd) || isCurrentDate(dateStart) || isCurrentDate(dateEnd)) {
            log.error("Date should not be current or future date");
            isValid = false;
        }
        if (dateEnd.isBefore(dateStart)) {
            log.error("End date should be greater than start date");
            isValid = false;
        }
        return isValid;
    }

    /**
     * Method is used to check if date is future date
     *
     * @param date
     *            {@link java.util.Date}
     * 
     * @return boolean true if date is future date false if date is not future
     *         date
     * 
     */
    /**
     * Checks if the given date is in the future.
     *
     * @param date the date to check
     * @return true if future date, false otherwise
     */
    public static boolean isFutureDate(LocalDate date) {
        return date.isAfter(LocalDate.now());
    }

    /**
     * Method is used to check if date is current date
     *
     * @param date
     *            {@link java.util.Date}
     * 
     * @return boolean true if date is current date false if date is not current
     *         date
     * 
     */
    /**
     * Checks if the given date is today.
     *
     * @param date the date to check
     * @return true if current date, false otherwise
     */
    public static boolean isCurrentDate(LocalDate date) {
        return date.isEqual(LocalDate.now());
    }
    
    /**
     * Method is used to get the date by passing the before date
     * 
     * @param currentDateString
     *            Date
     * @param days
     * 
     * @return String date
     * 
     */
    /**
     * Gets the date N days before the given date.
     *
     * @param currentDateString the current date string
     * @param days              number of days before
     * @return formatted date string
     */
    public static String getNDaysBeforeGivenDate(String currentDateString, int days) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(ApplicationConstant.DATE_FORMAT);
        LocalDate date = LocalDate.parse(currentDateString, formatter);
        LocalDate result = date.minusDays(days);
        return result.format(formatter);
    }
    
    /**
     * Method is used to get the date by passing the before date
     * 
     * @param currentDateString
     *            Date
     * @param days
     * 
     * @return String date
     * 
     */
    /**
     * Gets the date N days after the given date.
     *
     * @param currentDateString the current date string
     * @param days              number of days after
     * @return formatted date string
     */
    public static String getNDaysAfterGivenDate(String currentDateString, int days) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(ApplicationConstant.DATE_FORMAT);
        LocalDate date = LocalDate.parse(currentDateString, formatter);
        LocalDate result = date.plusDays(days);
        return result.format(formatter);
    }
    
    /**
     * Method is used to get the difference between two dates
     * 
     * @param sDate
     *            Start Date
     * @param endDate
     *            End Date
     * 
     * @return String formatted date
     * 
     */
    /**
     * Gets the number of days between two dates.
     *
     * @param sDate    start date string
     * @param endDate  end date string
     * @return number of days between
     */
    public static int daysBetweenTwoDates(String sDate, String endDate) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate start = LocalDate.parse(sDate, formatter);
        LocalDate end = LocalDate.parse(endDate, formatter);
        return (int) ChronoUnit.DAYS.between(start, end);
    }
    
    /**
     * Method is used to check if start date is less than end date
     *
     * @param date1
     *            Object of {@link java.util.Date} class
     * @param date2
     *            Object of {@link java.util.Date} class
     * 
     * @return boolean true if start date is less than end date false if start
     *         date is greater than end date
     * 
     */
    /**
     * Checks if date1 is after date2.
     *
     * @param date1 first date
     * @param date2 second date
     * @return true if date1 is after date2, false otherwise
     */
    public static boolean isAfterDay(LocalDate date1, LocalDate date2) {
        return date1.isAfter(date2);
    }
    
    /**
     * Method is used to get the start date of the previous month
     * 
     * @param timezone
     * 
     * @return String formatted date
     * 
     */
    /**
     * Gets the start date of the previous month in the given timezone.
     *
     * @param timezone the timezone ID
     * @return formatted date string
     */
    public static String getStartDateOfPreviousMonth(String timezone) {
        ZoneId zoneId = ZoneId.of(timezone);
        LocalDate now = LocalDate.now(zoneId);
        LocalDate firstDayPrevMonth = now.minusMonths(1).withDayOfMonth(1);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(ApplicationConstant.DATE_FORMAT);
        return firstDayPrevMonth.format(formatter);
    }
    
    /**
     * Method is used to get the last date of the previous month
     * 
     * @param timezone
     * 
     * @return String formatted date
     * 
     */
    /**
     * Gets the last date of the previous month in the given timezone.
     *
     * @param timezone the timezone ID
     * @return formatted date string
     */
    public static String getLastDateOfPreviousMonth(String timezone) {
        ZoneId zoneId = ZoneId.of(timezone);
        LocalDate now = LocalDate.now(zoneId);
        LocalDate lastDayPrevMonth = now.minusMonths(1).withDayOfMonth(now.minusMonths(1).lengthOfMonth());
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(ApplicationConstant.DATE_FORMAT);
        return lastDayPrevMonth.format(formatter);
    }
}
