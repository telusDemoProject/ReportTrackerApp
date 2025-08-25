package com.mb.app.r.dsp.test.beans;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.junit.Test;
import org.meanbean.lang.Factory;
import org.meanbean.test.BeanTester;
import com.mb.app.r.dsp.beans.AuthRequestData;
import com.mb.app.r.dsp.beans.AuthResponseData;
import com.mb.app.r.dsp.beans.MarketBean;
import com.mb.app.r.dsp.beans.ReportDataResponse;
import com.mb.app.r.dsp.beans.ReportDelivery;
import com.mb.app.r.dsp.beans.ReportScheduleResponse;
import com.mb.app.r.dsp.beans.ReportStatusParam;
import com.mb.app.r.dsp.beans.RequestData;
import com.mb.app.r.dsp.beans.Result;
import com.mb.app.r.dsp.beans.ScheduleParam;
import com.mb.app.r.dsp.beans.ScheduleResponse;
import nl.jqno.equalsverifier.EqualsVerifier;
import nl.jqno.equalsverifier.Warning;

/**
 * The Test class provides generic methods for testing of bean methods hashcode,
 * setter and getters in project.
 *
 * @param <T>
 *            the generic type
 * 
 * @author gsingh5
 */
public abstract class AbstractBeanTest<T> {
    @Test
    public void equalsAndHashCodeContract_NonBaseEntity() {
        EqualsVerifier.forClass(getBeanInstance().getClass()).suppress(Warning.STRICT_INHERITANCE, Warning.NONFINAL_FIELDS, Warning.INHERITED_DIRECTLY_FROM_OBJECT).verify();

    }

    /**
     * Generic method for the getter and setter correctness.
     *
     * @throws Exception
     *             the exception
     */
    @Test
    public void getterAndSetterCorrectness() throws Exception {
        final BeanTester beanTester = new BeanTester();
        beanTester.getFactoryCollection().addFactory(Date.class, new LocalDateTimeFactory());
        beanTester.testBean(getBeanInstance().getClass());
    }

    /**
     * Generic method for Equals and hash code contract verification for normal
     * bean classes.
     */
    @Test
    public void equalsAndHashCodeContract() {
    	
        EqualsVerifier.forClass(getBeanInstance().getClass()).suppress(Warning.STRICT_INHERITANCE, Warning.NONFINAL_FIELDS, Warning.INHERITED_DIRECTLY_FROM_OBJECT).verify();

    }

    /**
     * Generic method for Equals and hash code contract verification with custom
     * initializations.
     */
    @Test
	public void equalsAndHashCodeContractCustom() {
		List<String> list1 = new ArrayList<>();
		list1.add("123");
		List<String> list2 = new ArrayList<>();
		list2.add("345");

		AuthRequestData authRequestData1 = new AuthRequestData();
		authRequestData1.setLogin("login1");
		authRequestData1.setPassword("password1");
		AuthRequestData authRequestData2 = new AuthRequestData();
		authRequestData2.setLogin("login2");
		authRequestData2.setPassword("password2");

		MarketBean marketBean1 = new MarketBean();
		List<String> partnerIds1 = new ArrayList<>();
		partnerIds1.add("123");
		partnerIds1.add("456");
		marketBean1.setPartnerIds(partnerIds1);
		MarketBean marketBean2 = new MarketBean();
		List<String> partnerIds2 = new ArrayList<>();
		partnerIds2.add("789");
		partnerIds2.add("567");
		marketBean2.setPartnerIds(partnerIds2);

		RequestData requestData1 = new RequestData();
		requestData1.setFileType("F002");
		requestData1.setMarketBean(marketBean1);
		RequestData requestData2 = new RequestData();
		requestData2.setFileType("GEO");
		requestData2.setMarketBean(marketBean2);

		AuthResponseData authResponseData1 = new AuthResponseData();
		authResponseData1.setToken("token1");
		AuthResponseData authResponseData2 = new AuthResponseData();
		authResponseData2.setToken("token2");

		ReportDataResponse reportDataResponse1 = new ReportDataResponse();
		Result result1 = new Result();
		result1.setReportScheduleId(111);
		result1.setReportScheduleName("reportScheduleName1");
		ReportDelivery reportDelivery1 = new ReportDelivery();
		reportDelivery1.setDeliveredPath("deliveredPath1");
		reportDelivery1.setDownloadURL("downloadURL1");
		List<ReportDelivery> reportDeliveries1 = new ArrayList<>();
		reportDeliveries1.add(reportDelivery1);
		result1.setReportDeliveries(reportDeliveries1);
		List<Result> results1 = new ArrayList<>();
		results1.add(result1);
		reportDataResponse1.setResult(results1);
		ReportDataResponse reportDataResponse2 = new ReportDataResponse();
		Result result2 = new Result();
		result2.setReportScheduleId(222);
		result2.setReportScheduleName("reportScheduleName2");
		ReportDelivery reportDelivery2 = new ReportDelivery();
		reportDelivery2.setDeliveredPath("deliveredPath2");
		reportDelivery2.setDownloadURL("downloadURL2");
		List<ReportDelivery> reportDeliveries2 = new ArrayList<>();
		reportDeliveries2.add(reportDelivery2);
		result2.setReportDeliveries(reportDeliveries2);
		List<Result> results2 = new ArrayList<>();
		results2.add(result2);
		reportDataResponse2.setResult(results2);

		ReportScheduleResponse reportScheduleResponse1 = new ReportScheduleResponse();
		reportScheduleResponse1.setCompleted(true);
		reportScheduleResponse1.setReportScheduleName("reportScheduleName1");
		reportScheduleResponse1.setReportScheduleId(111);
		ReportScheduleResponse reportScheduleResponse2 = new ReportScheduleResponse();
		reportScheduleResponse2.setCompleted(false);
		reportScheduleResponse2.setReportScheduleName("reportScheduleName2");
		reportScheduleResponse2.setReportScheduleId(222);

		ReportStatusParam reportStatusParam1 = new ReportStatusParam();
		reportStatusParam1.setPageSize(1);
		reportStatusParam1.setPageStartIndex(0);
		reportStatusParam1.setPartnerIds(partnerIds1);
		reportStatusParam1.setExecutionSpansStartDate("2021-10-07");
		reportStatusParam1.setExecutionSpansEndDate("2021-10-13");
		ReportStatusParam reportStatusParam2 = new ReportStatusParam();
		reportStatusParam2.setPageSize(1);
		reportStatusParam2.setPageStartIndex(0);
		reportStatusParam2.setPartnerIds(partnerIds2);
		reportStatusParam2.setExecutionSpansStartDate("2021-11-14");
		reportStatusParam2.setExecutionSpansEndDate("2021-11-20");

		ScheduleParam scheduleParam1 = new ScheduleParam();
		scheduleParam1.setReportScheduleName("F002_MY_9zuy3l9q_21061110");
		scheduleParam1.setReportFileFormat("CSV");
		scheduleParam1.setPartnerFilters(partnerIds1);
		scheduleParam1.setReportStartDateInclusive("2021-06-10T00:00:00-04:00");
		scheduleParam1.setReportEndDateExclusive("2021-06-11T00:00:00-04:00");
		scheduleParam1.setReportFrequency("Once");
		ScheduleParam scheduleParam2 = new ScheduleParam();
		scheduleParam2.setReportScheduleName("F002_US_eym22p2_21061110");
		scheduleParam2.setReportFileFormat("CSV");
		scheduleParam2.setPartnerFilters(partnerIds1);
		scheduleParam2.setReportStartDateInclusive("2021-06-12T00:00:00-04:00");
		scheduleParam2.setReportEndDateExclusive("2021-06-13T00:00:00-04:00");
		scheduleParam2.setReportFrequency("Once");

		ScheduleResponse scheduleResponse1 = new ScheduleResponse();
		scheduleResponse1.setReportScheduleName("F002_MY_9zuy3l9q_21061110");
		scheduleResponse1.setPartnerFilters(partnerIds1);
		scheduleResponse1.setReportFrequency("Once");
		scheduleResponse1.setReportScheduleId(111);
		ScheduleResponse scheduleResponse2 = new ScheduleResponse();
		scheduleResponse2.setReportScheduleName("F002_US_eym22p2_21061110");
		scheduleResponse2.setPartnerFilters(partnerIds1);
		scheduleResponse2.setReportFrequency("Once");
		scheduleResponse2.setReportScheduleId(222);

		EqualsVerifier.forClass(getBeanInstance().getClass()).withPrefabValues(AuthRequestData.class, authRequestData1, authRequestData2).withPrefabValues(List.class, list1, list2)
				.withPrefabValues(MarketBean.class, marketBean1, marketBean2).withPrefabValues(AuthResponseData.class, authResponseData1, authResponseData2)
				.withPrefabValues(ReportDataResponse.class, reportDataResponse1, reportDataResponse2)
				.withPrefabValues(ReportScheduleResponse.class, reportScheduleResponse1, reportScheduleResponse2)
				.withPrefabValues(ReportStatusParam.class, reportStatusParam1, reportStatusParam2).withPrefabValues(ScheduleParam.class, scheduleParam1, scheduleParam2)
				.withPrefabValues(ScheduleResponse.class, scheduleResponse1, scheduleResponse2).withPrefabValues(MarketBean.class, marketBean1, marketBean2)
				.withPrefabValues(RequestData.class, requestData1, requestData2).suppress(Warning.STRICT_INHERITANCE, Warning.NONFINAL_FIELDS).verify();
	}

    /**
     * Gets the bean instance that need to be unit tested.
     *
     * @return the bean instance
     */
    protected abstract T getBeanInstance();

    /**
     * Concrete Factory that creates a LocalDateTime.
     */
    class LocalDateTimeFactory implements Factory<Object> {

		public Date create() {
			return new Date();
		}
	}
}