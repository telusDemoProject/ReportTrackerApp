package com.mb.app.r.dsp;

import com.mb.app.r.dsp.dto.WeatherResponseDTO;
import com.mb.app.r.dsp.service.WeatherReportDataService;
import com.mb.app.r.dsp.service.WeatherService;
import com.mb.app.r.dsp.util.CsvExporter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Slf4j
@SpringBootApplication
@ComponentScan({ "com.mb.app.r.*" })
@EnableAutoConfiguration
@EnableAspectJAutoProxy
public class WeatherReportConsole {
    //create a static block to set System property
    static {
        System.setProperty("https.protocols", "TLSv1,TLSv1.1,TLSv1.2");
        System.setProperty("javax.net.ssl.trustStore", "");
        System.setProperty("javax.net.ssl.trustStorePassword", "");
        System.setProperty("com.sun.net.ssl.checkRevocation", "false");
        System.setProperty("sun.security.ssl.allowUnsafeRenegotiation", "true");
    }
    @Value("${app.city}")
    private String city;

    @Autowired
    private WeatherService weatherService;
    @Autowired
    private WeatherReportDataService weatherReportDataService;
    @Autowired
    private CsvExporter csvExporter;

    public static void main(String[] args) {
        ConfigurableApplicationContext context = new SpringApplicationBuilder(WeatherReportConsole.class).web(WebApplicationType.NONE).run(args);
        log.info("Weather report process has started.");
        WeatherReportConsole weatherReport = context.getBean(WeatherReportConsole.class);
        weatherReport.run();
        log.info("Weather report process has ended.");
    }

    void run() {
        WeatherResponseDTO response = weatherService.getWeather(city);
        try {
            weatherReportDataService.generateWeatherReport(response);
            log.info("Weather Report exported successfully. And Uploaded to S3 Bucket");
           } catch (Exception e) {
            System.out.println("Error while generating CSV: " + e.getMessage());
        }
    }
}
