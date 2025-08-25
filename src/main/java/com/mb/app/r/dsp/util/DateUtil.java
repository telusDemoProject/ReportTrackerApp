package com.mb.app.r.dsp.util;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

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
    public static String getPreviousDate(String timezone) {
        Date date;
        DateFormat dateFormat = new SimpleDateFormat(ApplicationConstant.DATE_FORMAT);
        dateFormat.setTimeZone(TimeZone.getTimeZone(timezone));
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone(timezone));
        calendar.add(Calendar.DAY_OF_YEAR, -1);
        date = calendar.getTime();
        return dateFormat.format(date);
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
    public static String getStartDate(String endDate, int noOfDaysBack) throws java.text.ParseException {
        Calendar c = Calendar.getInstance(TimeZone.getTimeZone(ApplicationConstant.TIMEZONE));
        DateFormat df = new SimpleDateFormat(ApplicationConstant.DATE_FORMAT);
        Date myDate = df.parse(endDate.trim());
        c.setTime(myDate);
        c.add(Calendar.DATE, -(noOfDaysBack - 1));
        return df.format(new Date(c.getTimeInMillis()));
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
	public static String getEndDate(String startDate, int noOfDaysNext) throws java.text.ParseException {
		Calendar c = Calendar.getInstance(TimeZone.getTimeZone(ApplicationConstant.TIMEZONE));
		DateFormat df = new SimpleDateFormat(ApplicationConstant.DATE_FORMAT);
		Date myDate = df.parse(startDate.trim());
		c.setTime(myDate);
		c.add(Calendar.DATE, noOfDaysNext);
		return df.format(new Date(c.getTimeInMillis()));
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
	public static boolean isDateValid(String sDate, String eDate) throws ParseException {
        boolean isValid = true;
        DateFormat dateFormat = new SimpleDateFormat(ApplicationConstant.DATE_FORMAT);
        try {
            Date dateStart = dateFormat.parse(sDate);
            Date dateEnd = dateFormat.parse(eDate);
            if (isFutureDate(dateStart) || isFutureDate(dateEnd) || isCurrentDate(dateStart) || isCurrentDate(dateEnd)) {
                log.error("Date should not be current or future date");
                isValid = false;
            }
            if (isAfterDay(dateStart, dateEnd)) {
                log.error("End date should be greater than start date");
                isValid = false;
            }
        } catch (ParseException e) {
            log.error("Error while validating date! " + e);
            throw e;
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
    public static boolean isFutureDate(Date date) {
        Date currentDate = new Date();
        Calendar calDate = Calendar.getInstance(TimeZone.getTimeZone(ApplicationConstant.TIMEZONE));
        calDate.setTime(date);
        Calendar calCurrent = Calendar.getInstance(TimeZone.getTimeZone(ApplicationConstant.TIMEZONE));
        calCurrent.setTime(currentDate);
        if (calDate.get(Calendar.ERA) < calCurrent.get(Calendar.ERA))
            return false;
        if (calDate.get(Calendar.ERA) > calCurrent.get(Calendar.ERA))
            return true;
        if (calDate.get(Calendar.YEAR) < calCurrent.get(Calendar.YEAR))
            return false;
        if (calDate.get(Calendar.YEAR) > calCurrent.get(Calendar.YEAR))
            return true;
        return calDate.get(Calendar.DAY_OF_YEAR) > calCurrent.get(Calendar.DAY_OF_YEAR);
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
    public static boolean isCurrentDate(Date date) {
        Date currentDate = new Date();
        Calendar cal1 = Calendar.getInstance(TimeZone.getTimeZone(ApplicationConstant.TIMEZONE));
        cal1.setTime(date);
        Calendar cal2 = Calendar.getInstance(TimeZone.getTimeZone(ApplicationConstant.TIMEZONE));
        cal2.setTime(currentDate);
        if (cal1.get(Calendar.ERA) < cal2.get(Calendar.ERA))
            return false;
        if (cal1.get(Calendar.ERA) > cal2.get(Calendar.ERA))
            return true;
        if (cal1.get(Calendar.YEAR) < cal2.get(Calendar.YEAR))
            return false;
        if (cal1.get(Calendar.YEAR) > cal2.get(Calendar.YEAR))
            return true;
        return cal1.get(Calendar.DAY_OF_YEAR) == cal2.get(Calendar.DAY_OF_YEAR);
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
    public static String getNDaysBeforeGivenDate(String currentDateString, int days) throws ParseException {
        DateFormat dateFormat = new SimpleDateFormat(ApplicationConstant.DATE_FORMAT);
        String startDate = "";
        Date date;
        long millisInDay = 1000 * 60 * 60 * 24l;
        date = dateFormat.parse(currentDateString);
        startDate = dateFormat.format(date.getTime() - millisInDay * days);
        return startDate;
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
    public static String getNDaysAfterGivenDate(String currentDateString, int days) throws ParseException {
        DateFormat dateFormat = new SimpleDateFormat(ApplicationConstant.DATE_FORMAT);
        String startDate = "";
        Date date;
        long millisInDay = 1000 * 60 * 60 * 24l;
        date = dateFormat.parse(currentDateString);
        startDate = dateFormat.format(date.getTime() + millisInDay * days);
        return startDate;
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
    public static int daysBetweenTwoDates(String sDate, String endDate) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Calendar cal = Calendar.getInstance();
        cal.setTime(sdf.parse(sDate));
        long startDateMS = cal.getTimeInMillis();
        cal.setTime(sdf.parse(endDate));
        long endDateMS = cal.getTimeInMillis();
        long diff = endDateMS - startDateMS;
        int numOfDays = (int) (diff / (1000 * 60 * 60 * 24));
        return numOfDays;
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
    public static boolean isAfterDay(Date date1, Date date2) {
        Calendar cal1 = Calendar.getInstance();
        cal1.setTime(date1);
        Calendar cal2 = Calendar.getInstance();
        cal2.setTime(date2);
        if (cal1.get(Calendar.YEAR) < cal2.get(Calendar.YEAR))
            return false;
        if (cal1.get(Calendar.YEAR) > cal2.get(Calendar.YEAR))
            return true;
        return cal1.get(Calendar.DAY_OF_YEAR) > cal2.get(Calendar.DAY_OF_YEAR);
    }
    
    /**
     * Method is used to get the start date of the previous month
     * 
     * @param timezone
     * 
     * @return String formatted date
     * 
     */
    public static String getStartDateOfPreviousMonth(String timezone) {
        DateFormat dateFormat = new SimpleDateFormat(ApplicationConstant.DATE_FORMAT);
        dateFormat.setTimeZone(TimeZone.getTimeZone(timezone));
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.MONTH, -1);
        cal.set(Calendar.DATE, 1);
        return dateFormat.format(cal.getTime());
    }
    
    /**
     * Method is used to get the last date of the previous month
     * 
     * @param timezone
     * 
     * @return String formatted date
     * 
     */
    public static String getLastDateOfPreviousMonth(String timezone) {
        DateFormat dateFormat = new SimpleDateFormat(ApplicationConstant.DATE_FORMAT);
        dateFormat.setTimeZone(TimeZone.getTimeZone(timezone));
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.MONTH, -1);
        cal.set(Calendar.DATE, cal.getActualMaximum(Calendar.DATE));
        return dateFormat.format(cal.getTime());
    }
}
