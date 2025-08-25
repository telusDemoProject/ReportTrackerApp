package com.mb.app.r.dsp;

import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

import com.mb.app.r.dsp.beans.RequestData;
import com.mb.app.r.dsp.constant.ApplicationConstant;
import com.mb.app.r.dsp.service.JiraDataService;
import com.mb.app.r.dsp.util.DateUtil;
import com.mb.app.r.dsp.validation.ValidatorService;
import com.mb.app.r.dsp.validation.impl.ValidatorImpl;

import lombok.extern.slf4j.Slf4j;

/**
 * The Class JiraDeeperReport is the starting class for
 * Spring boot Application It is used to automatically generate daily partner
 * reports for a week.
 * 
 *
 */

@Slf4j
@SpringBootApplication
@ComponentScan({ "com.mb.app.r.*" })
@EnableAutoConfiguration
@EnableAspectJAutoProxy
public class JiraDeeperReport {

    /**
     * The main method, Used to run the app
     * 
     * @param args
     *            the arguments
     */
    public static void main(String[] args) {
        ConfigurableApplicationContext context = new SpringApplicationBuilder(JiraDeeperReport.class).web(WebApplicationType.NONE).run(args);
        JiraDeeperReport jiraIDF1Console = new JiraDeeperReport();
        jiraIDF1Console.run(context, args);
        System.exit(0);
    }

    /**
     * The main method, Used to run the app
     * 
     * @param context
     *            {@link org.springframework.context.ConfigurableApplicationContext}
     * @param sDate
     *            startDate
     * @param args
     *            arguments for report
     * 
     */
    public void run(ConfigurableApplicationContext context, String[] args) {
        log.info("Jira Daily auto report process has started");
        ValidatorService<RequestData> validatorServiceDeeper = new ValidatorImpl();
        RequestData reqData = new RequestData();
        reqData.setScriptType(ApplicationConstant.SCRIPT_TYPE_AUTO);
        reqData.setPartnerAvailable(true);
        reqData.setFileType(ApplicationConstant.DEEPER);
        if (args.length == 0) {
            log.info("Please specify market Code.");
            return;
        } else if (args.length > 1) {
            reqData.setParamType(args[1]);
        }
        reqData.setMarketCode(args[0]);
        if (validatorServiceDeeper.validateMarket(reqData) && validatorServiceDeeper.validateDeeperParam(reqData)) {
        	String endDate = DateUtil.getPreviousDate(reqData.getMarketBean().getTimeZone());
			String startDate = endDate;
			reqData.setStartDate(startDate);
			reqData.setEndDate(endDate);
            JiraDataService jiraReportService = context.getBean(JiraDataService.class);
            log.info("Started fetching TRAS  " +  args[1] +" Daily report data for market " + args[0] );
            jiraReportService.getJiraScheduleReportData(reqData);
            log.info("Completed TRAS  " + args[1] +" Daily report data for market " + args[0] );
        }
        log.info("Jira Daily auto report process has ended");
    }
}
