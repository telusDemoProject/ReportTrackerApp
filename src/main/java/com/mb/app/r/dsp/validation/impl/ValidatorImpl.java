package com.mb.app.r.dsp.validation.impl;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import com.mb.app.r.dsp.beans.MarketBean;
import com.mb.app.r.dsp.beans.RequestData;
import com.mb.app.r.dsp.constant.ApplicationConstant;
import com.mb.app.r.dsp.util.CommonUtil;
import com.mb.app.r.dsp.util.DateUtil;
import com.mb.app.r.dsp.validation.ValidatorService;

/**
 * Class is used to validate the date passed by User from CLI
 *
 * @author gsingh5
 */

@Slf4j
@Service
public class ValidatorImpl implements ValidatorService<RequestData> {

    /**
     * This function is used for date validation for daily report
     * 
//     * @param baiduParamData
     *            Object of {@link com.mb.app.r.dsp.beans.RequestData}
     * 
     * @return true if valid date is passed otherwise return false
     * 
     */
    @Override
    public boolean validateDailyDate(RequestData requestData) {
    	boolean isValid = false;
        try {
        	if (DateUtil.isDateValid(requestData.getStartDate(), requestData.getEndDate())) {
				if (DateUtil.daysBetweenTwoDates(requestData.getStartDate(), requestData.getEndDate()) <= 6) {
					isValid = true;
				} else {
					log.error(requestData.getFileType() + " :: Please enter the dates within range of max one day");
				}
            }
        } catch (ParseException e) {
            log.error("Error occured while validating date:" + e);
            isValid = false;
        }
        return isValid;
    }
    
    /**
     * This function is used for date validation for monthly report
     * 
//     * @param baiduParamData
     *            Object of {@link com.mb.app.r.dsp.beans.RequestData}
     * 
     * @return true if valid date is passed otherwise return false
     * 
     */
    @Override
    public boolean validateMonthlyDate(RequestData requestData) {
    	boolean isValid = false;
        try {
        	if (DateUtil.isDateValid(requestData.getStartDate(), requestData.getEndDate())) {
				if (DateUtil.daysBetweenTwoDates(requestData.getStartDate(), requestData.getEndDate()) <= 31) {
					isValid = true;
				} else {
					log.error(requestData.getFileType() + " :: Please enter the dates within range of max 31 days");
				}
            }
        } catch (ParseException e) {
            log.error("Error occured while validating date:" + e);
            isValid = false;
        }
        return isValid;
    }

    /**
     * This function is used for market validation
     * 
     * @param requestData
     *            Object of {@link com.mb.app.r.dsp.beans.RequestData}
     * 
     * @return true if valid market code is passed otherwise return false
     * 
     */
    @Override
    public boolean validateMarket(RequestData requestData) {
    	MarketBean marketBean = CommonUtil.loadMarketSpecification(ApplicationConstant.MARKET_FILE_LOCATION, requestData);
        if (marketBean != null) {
            requestData.setMarketBean(marketBean);
            return true;
        } else {
            log.error(requestData.getFileType() + " :: Please enter valid market code.");
        }
        return false;
    }
    
    /**
     * This function is used for market validation
     * 
     * @param requestData
     *             Object of {@link com.mb.app.r.dsp.beans.RequestData}
     * 
     * @return true if valid deeper param type is passed otherwise return false
     * 
     */
    @Override
    public boolean validateDeeperParam(RequestData requestData) {
    	String paramType = requestData.getParamType();
		if (ApplicationConstant.PMP.equals(paramType) || ApplicationConstant.DEVICE.equals(paramType) || ApplicationConstant.GEO.equals(paramType) || ApplicationConstant.URL.equals(paramType)) {
            return true;
        } else {
            log.error(" Please enter valid deeper param type.");
            return false;
        }
    }
    
    /**
     * This function is used for market validation
     * 
     * @param requestData
     *             Object of {@link com.mb.app.r.dsp.beans.RequestData}
     * 
     * @return true if valid idf report type is passed otherwise return false
     * 
     */
    @Override
    public boolean validateIdfReportType(RequestData requestData) {
        if (("F002".equals(requestData.getFileType()))) {
            return true;
        } else {
            log.error(" Please enter valid IDF report.");
            return false;
        }
    }
    
    /**
	 * Validate the scheduleIds
	 * 
	 * @param requestData Object of
	 *                    {@link com.mb.app.r.dsp.beans.RequestData}
	 * @return true/false
	 */
	@Override
	public boolean validateScheduleIds(RequestData requestData, String scheduleIds) {
		String[] splits = scheduleIds.split(",");
		Set<Integer> scheduleIdSet = new LinkedHashSet<>();
		boolean flag = true;
		for (String scheduleIdString : splits) {
			try {
				Integer scheduleId = Integer.parseInt(scheduleIdString.trim());
				scheduleIdSet.add(scheduleId);
			} catch (NumberFormatException e) {
				flag = false;
				log.error("Please enter valid queryIds");
			}
		}
		List<Integer> scheduleIdList = new ArrayList<>();
		scheduleIdList.addAll(scheduleIdSet);
		requestData.setScheduleIds(scheduleIdList);
		return flag;
	}

}
