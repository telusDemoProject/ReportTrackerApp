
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
import com.mb.app.r.dsp.validation.ValidatorService;

import lombok.extern.slf4j.Slf4j;

/**
 * The Class JiraDeeperConsole is the starting class for Spring boot
 * Application It is used to automatically generate daily reports
 * 
 *
 */

@Slf4j
@SpringBootApplication
@ComponentScan({ "com.mb.app.r.*" })
@EnableAutoConfiguration
@EnableAspectJAutoProxy
public class JiraConsole {

	/**
	 * The main method, Used to run the app
	 * 
	 * @param args the arguments
	 */
	public static void main(String[] args) {
		// Only run the main logic if not running under a Spring test context
		if (System.getProperty("spring.test.context.active") == null) {
			ConfigurableApplicationContext context = new SpringApplicationBuilder(JiraConsole.class).web(WebApplicationType.NONE).run(args);
			log.info("Jira Daily manual report process has started for partner reporting.");
			JiraConsole jiraReport = new JiraConsole();

			log.info(" Arguments Length ::" + args.length);
			if (args.length < 3 ) {
				log.info("DEEPER :: Please specify market code, param type, start date in yyyy-MM-dd format, end date in yyyy-MM-dd  for Jira");
				return;
			} /*
				 * else if(args.length == 4) { paramType = args[3]; }
				 */
            
			String marketCode = args[0].trim();
			log.info("DEEPER :: market code : {}", args[0]);        
			String startDate = args[1].trim();
			log.info("DEEPER :: start date in yyyy-MM-dd format : {}", args[1]);
			String endDate = args[2].trim();
			log.info("DEEPER :: end date in yyyy-MM-dd format : {}", args[2]);
			String paramType = args[3].trim();
			log.info("DEEPER :: param type : {}", paramType);
            
			jiraReport.run(context, startDate, endDate, paramType, marketCode);
			log.info("Jira Daily manual report process for partner reporting has ended.");
			System.exit(0);
		}
	}

	/**
	 * The main method, Used to run the app
	 * 
	 * @param context    {@link org.springframework.context.ConfigurableApplicationContext}
	 * @param startDate
	 * @param endDate
	 * @param paramType
	 * @param marketCode
	 */
	@SuppressWarnings("unchecked")
	public void run(ConfigurableApplicationContext context, String startDate, String endDate, String paramType, String marketCode) {
		ValidatorService<RequestData> validatorServiceDeeper = context.getBean(ValidatorService.class);
		RequestData reqData = new RequestData();
		reqData.setScriptType(ApplicationConstant.SCRIPT_TYPE_MANUAL);
		reqData.setStartDate(startDate);
		reqData.setEndDate(endDate);
		reqData.setMarketCode(marketCode);
		reqData.setFileType(ApplicationConstant.DEEPER);
		reqData.setParamType(paramType);
		reqData.setPartnerAvailable(true);
		if (validatorServiceDeeper.validateDailyDate(reqData) && validatorServiceDeeper.validateMarket(reqData) && validatorServiceDeeper.validateDeeperParam(reqData)) {
			JiraDataService jiraReportService = context.getBean(JiraDataService.class);
			log.info("Started fetching TRAS  " + paramType + " Daily Report data for market " + marketCode);
			jiraReportService.getJiraDeeperReportData(reqData);
			log.info("Completed TRAS  " + paramType + " Daily Report data for market " + marketCode);
		}
	}
	
}
