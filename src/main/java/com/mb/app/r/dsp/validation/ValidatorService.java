package com.mb.app.r.dsp.validation;

/**
 * Base Interface for validation service to validate the data passed by User
 * from CLI
 * 
 * @param <T>
 *
 * @author gsingh5
 */
public interface ValidatorService<T> {

    /**
     * Validate the data passed by user from CLI. Can be used for date and param
     *
     * @param t
     *            any object
     * @return T any class object
     */
    public boolean validateDailyDate(T t);
    
    /**
     * Validate the date passed by user from CLI. Can be used for date and param
     *
     * @param t
     *            any object
     * @return T any class object
     */
    public boolean validateMonthlyDate(T t);

    /**
     * Validate the market code passed by user from CLI.
     *
     * @param t
     *            any object
     * @return T any class object
     */
    public boolean validateMarket(T t);

    /**
     * This function is used for market validation
     * 
     * @param requestData
     *             Object of {@link com.mb.app.r.dsp.beans.RequestData}
     * 
     * @return true if valid deeper param type is passed otherwise return false
     * 
     */
    public boolean validateDeeperParam(T t);
    
    /**
     * Validate the report Type code passed by user from CLI.
     *
     * @param t
     *            any object
     * @return T any class object
     */
    public boolean validateIdfReportType(T t);
    
    /**
	 * Validate the scheduleIds
	 * 
	 * @param requestData Object of
	 *                    {@link com.mb.app.r.dsp.beans.RequestData}
	 * @return true/false
	 */
	public boolean validateScheduleIds(T t, String scheduleIds);

}
