package com.mb.app.r.dsp.test.util;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import java.time.LocalDate;
import org.apache.commons.lang3.time.DateUtils;
import org.junit.jupiter.api.Test;
import com.mb.app.r.dsp.constant.ApplicationConstant;
import com.mb.app.r.dsp.test.serviceImpl.BaseTest;
import com.mb.app.r.dsp.util.DateUtil;

public class DateUtilTest {

    /**
     * Test private constructors.
     *
     * @throws InstantiationException
     *             the instantiation exception
     * @throws IllegalAccessException
     *             the illegal access exception
     * @throws IllegalArgumentException
     *             the illegal argument exception
     * @throws InvocationTargetException
     *             the invocation target exception
     */
    @Test
    public void testPrivateConstructors() throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        final Constructor<?>[] constructors = DateUtil.class.getDeclaredConstructors();
        for (Constructor<?> constructor : constructors) {
            assertTrue(Modifier.isPrivate(constructor.getModifiers()));
            constructor.setAccessible(true);
            constructor.newInstance();
        }
    }

    /**
     * 
     * Method to Test the
     * {@link com.mb.app.r.dsp.util.DateUtil#isDateValid(String)} method of
     * {@link com.mb.app.r.dsp.util.DateUtil} .
     * 
     * @throws ParseException
     * 
     */
    @Test
    public void testIsDateValid() throws ParseException {
        Date date = DateUtils.addDays(new Date(), 1);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String startDate=sdf.format(date);
        String endDate=sdf.format(date);
        assertTrue(DateUtil.isDateValid(startDate, endDate) == false);
    }
    
    /**
     * 
     * Method to Test the
     * {@link com.mb.app.r.dsp.util.DateUtil#isDateValid(String)} method of
     * {@link com.mb.app.r.dsp.util.DateUtil} .
     * 
     * @throws ParseException
     * 
     */
    @Test
    public void testIsDateValidAfter() throws ParseException {
    	String startDate="2018-01-10";
        String endDate = "2018-01-09";
        assertTrue(DateUtil.isDateValid(startDate, endDate) == false);
    }
    
    /**
     * 
     * Method to Test the
     * {@link com.mb.app.r.dsp.util.DateUtil#isDateValid(String)} method of
     * {@link com.mb.app.r.dsp.util.DateUtil} .
     * 
     * @throws ParseException
     * 
     */
    @Test
    public void testIsDateValidAfterYear() throws ParseException {
    	String startDate="2019-01-10";
        String endDate = "2018-01-09";
        assertTrue(DateUtil.isDateValid(startDate, endDate) == false);
    }
    
    
    /**
     * 
     * Method to Test the
     * {@link com.mb.app.r.dsp.util.DateUtil#isDateValid(String)} method of
     * {@link com.mb.app.r.dsp.util.DateUtil} .
     * 
     * @throws ParseException
     * 
     */
    @Test
    public void testIsDateValidAfterYearLess() throws ParseException {
    	String startDate="2017-01-10";
        String endDate = "2018-01-09";
        assertTrue(DateUtil.isDateValid(startDate, endDate) == true);
    }
    
    /**
     * 
     * Method to Test the
     * {@link com.mb.app.r.dsp.util.DateUtil#isCurrentDate(Date)} method of
     * {@link com.mb.app.r.dsp.util.DateUtil} .
     * 
     * @throws ParseException
     * 
     */
    @Test
    public void testIsCurrentDate() throws ParseException {
    Date date = new Date();
    LocalDate localDate = date.toInstant().atZone(TimeZone.getDefault().toZoneId()).toLocalDate();
    assertTrue(DateUtil.isCurrentDate(localDate));
    }
    
    /**
     * 
     * Method to Test the
     * {@link com.mb.app.r.dsp.util.DateUtil#isCurrentDate(Date)} method of
     * {@link com.mb.app.r.dsp.util.DateUtil} .
     * 
     * @throws ParseException
     * 
     */
    @Test
    public void testIsCurrentDateYearGerater() throws ParseException {
        Date date = new Date();
        Calendar c = Calendar.getInstance(); 
        c.setTime(date); 
        c.add(Calendar.YEAR, 1);
        date = c.getTime();
        LocalDate localDate = date.toInstant().atZone(TimeZone.getDefault().toZoneId()).toLocalDate();
        assertFalse(DateUtil.isCurrentDate(localDate));
    }
    
    /**
     * 
     * Method to Test the
     * {@link com.mb.app.r.dsp.util.DateUtil#isCurrentDate(Date)} method of
     * {@link com.mb.app.r.dsp.util.DateUtil} .
     * 
     * @throws ParseException
     * 
     */
    @Test
    public void testIsCurrentDateYearLess() throws ParseException {
    Date date = new Date();
    Calendar c = Calendar.getInstance(); 
    c.setTime(date); 
    c.add(Calendar.YEAR, -1);
    date = c.getTime();
    LocalDate localDate = date.toInstant().atZone(TimeZone.getDefault().toZoneId()).toLocalDate();
    assertTrue(!DateUtil.isCurrentDate(localDate));
    }
    
    /**
     * 
     * Method to Test the
     * {@link com.mb.app.r.dsp.util.DateUtil#getPreviousDate(String)} method
     * of {@link com.mb.app.r.dsp.util.DateUtil} .
     * 
     */
    @Test
    public void testGetPreviousDate() {
        Date date = DateUtils.addDays(new Date(), -1);
        DateFormat dateFormat = new SimpleDateFormat(ApplicationConstant.DATE_FORMAT);
        String timezone="America/New_York";
        dateFormat.setTimeZone(TimeZone.getTimeZone(timezone));
        String yesterdayDate = dateFormat.format(date);
        assertTrue(yesterdayDate.equalsIgnoreCase(DateUtil.getPreviousDate(timezone)));

    }
    
    /**
     * 
     * Method to Test the
     * {@link com.mb.app.r.dsp.util.DateUtil#getStartDate(String, int)} method
     * of {@link com.mb.app.r.dsp.util.DateUtil} .
     * @throws ParseException 
     * 
     */
    @Test
    public void testGetStartDate() throws ParseException {
        final String endDate="2018-01-07";
        final String startDate="2018-01-04";
        assertTrue(startDate.equals(DateUtil.getStartDate(endDate, 4)));
    }
    
    /**
     * 
     * Method to Test the
     * {@link com.mb.app.r.dsp.util.DateUtil#getNDaysBeforeGivenDate(String, String)} method of
     * {@link com.mb.app.r.dsp.util.DateUtil} .
     * 
     * @throws ParseException
     * 
     */
    @Test
    public void testGetNDaysBeforeGivenDate() throws ParseException {
        String startDate="2018-01-01";
        String endDate = "2018-01-06";
        assertTrue(startDate.equals(DateUtil.getNDaysBeforeGivenDate(endDate, 5)));
    }
    
    /**
     * 
     * Method to Test the
     * {@link com.mb.app.r.dsp.util.DateUtil#getNDaysBeforeGivenDate(String, String)} method of
     * {@link com.mb.app.r.dsp.util.DateUtil} .
     * 
     * @throws ParseException
     * 
     */
    @Test
    public void testGetNDaysAfterGivenDate() throws ParseException {
        String startDate="2018-01-01";
        String endDate = "2018-01-06";
        assertFalse(startDate.equals(DateUtil.getNDaysAfterGivenDate(endDate, 5)));
    }
    
    
    /**
     * 
     * Method to Test the
     * {@link com.mb.app.r.dsp.util.DateUtil#daysBetweenTwoDates(String)} method of
     * {@link com.mb.app.r.dsp.util.DateUtil} .
     * 
     * @throws ParseException
     * 
     */
    @Test
    public void testDaysBetweenTwoDates() throws ParseException {
        String startDate="2018-01-01";
        String endDate = "2018-01-10";
        assertTrue(DateUtil.daysBetweenTwoDates(startDate, endDate)>6);
    }
}
