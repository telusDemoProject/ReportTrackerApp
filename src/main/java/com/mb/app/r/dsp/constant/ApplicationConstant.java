package com.mb.app.r.dsp.constant;

import java.time.format.DateTimeFormatter;
import java.util.Set;

/**
 * Application constants for the Report Tracker system.
 * <p>
 * This class contains all application-wide constants including date formats,
 * file configurations, API endpoints, template IDs, and other system parameters.
 * All constants are immutable and thread-safe for use across the application.
 * </p>
 * 
 * @author gsingh5
 * @version 2.0
 * @since 1.0
 */
public final class ApplicationConstant {
    
    /**
     * Private constructor to prevent instantiation.
     */
    private ApplicationConstant() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }

    // Date and Time Format Constants
    
    /**
     * Standard date format pattern (yyyy-MM-dd).
     */
    public static final String DATE_FORMAT = "yyyy-MM-dd";
    
    /**
     * Date format for file naming (yyyyMMdd).
     */
    public static final String DATE_FORMAT_FILE = "yyyyMMdd";
    
    /**
     * Short date format for file names (yyMMdd).
     */
    public static final String DATE_FORMAT_FILE_NAME = "yyMMdd";
    
    /**
     * DateTime format for file names including hour (yyMMddHH).
     */
    public static final String DATETIME_FORMAT_FILE_NAME = "yyMMddHH";
    
    /**
     * Output date format for reports (MM/dd/yyyy).
     */
    public static final String OUTPUT_DATE_FORMAT = "MM/dd/yyyy";
    
    /**
     * DateTimeFormatter for standard date format.
     */
    public static final DateTimeFormatter STANDARD_DATE_FORMATTER = DateTimeFormatter.ofPattern(DATE_FORMAT);
    
    // File and Directory Constants
    
    /**
     * File name prefix for TRAS reports.
     */
    public static final String FILE_NAME_PREFIX = "TRAS";
    
    /**
     * S3 bucket prefix for deeper console reports.
     */
    public static final String DEEPERBUCKETPREFIX = "deeper_console";
    
    /**
     * S3 bucket prefix for DSP IDF reports.
     */
    public static final String BUCKETPREFIX = "dsp_idf";
    
    /**
     * Output directory for generated files.
     */
    public static final String FILE_OUTPUT_DIR = "output";
    
    /**
     * File path separator.
     */
    public static final String FILE_SEPERATOR = "/";
    
    /**
     * CSV file extension.
     */
    public static final String FILE_EXTENSION = ".csv";
    
    /**
     * Location of headers mapping configuration file.
     */
    public static final String HEADERS_FILE_LOCATION = "files/headersmapping.json";
    
    /**
     * Location of application constants configuration file.
     */
    public static final String CONFIG_FILE_LOCATION = "files/constants.properties";
    
    /**
     * Location of IDF request parameters configuration file.
     */
    public static final String REQUESTPARAMS_IDF_FILE_LOCATION = "files/requestparam-idf.json";
    
    /**
     * Location of market specification configuration file.
     */
    public static final String MARKET_FILE_LOCATION = "files/marketspecification.json";
    
    /**
     * Location of IDF report creation parameters file.
     */
    public static final String CREATE_IDF_REPORT_PARAM = "files/createIDFReportparam.json";
    
    // System Constants
    
    /**
     * UTF-8 character encoding.
     */
    public static final String UTF_8 = "UTF-8";
    
    /**
     * Default timezone for operations.
     */
    public static final String TIMEZONE = "Asia/Shanghai";
    
    /**
     * Success status indicator.
     */
    public static final String SUCCESS = "success";
    
    /**
     * Start time suffix for date ranges.
     */
    public static final String TIME_START = "T00:00:00";
    
    /**
     * End time suffix for date ranges.
     */
    public static final String TIME_END = "T23:59:59";
    
    /**
     * Timezone offset for daylight saving time.
     */
    public static final String TIMEZONE_OFFSET_DST = "-04:00";
    
    /**
     * Standard timezone offset.
     */
    public static final String TIMEZONE_OFFSET = "-05:00";
    
    /**
     * Report format prefix.
     */
    public static final String PREFIX_REPORT_FORMAT = "1Day_";
    
    // Report Type Constants
    
    /**
     * IDF report type F001.
     */
    public static final String IDF1 = "F001";
    
    /**
     * IDF report type F002.
     */
    public static final String IDF2 = "F002";
    
    /**
     * IDF report type F003.
     */
    public static final String IDF3 = "F003";
    
    /**
     * IDF report type F004.
     */
    public static final String IDF4 = "F004";
    
    /**
     * IDF report type F005.
     */
    public static final String IDF5 = "F005";
    
    /**
     * Deeper report type.
     */
    public static final String DEEPER = "DEEPER";
    
    /**
     * Geographic report type.
     */
    public static final String GEO = "GEO";
    
    /**
     * URL report type.
     */
    public static final String URL = "URL";
    
    /**
     * Device report type.
     */
    public static final String DEVICE = "DEVICE";
    
    /**
     * Private Marketplace report type.
     */
    public static final String PMP = "PMP";
    
    /**
     * TrueView report type.
     */
    public static final String TRUEVIEW = "TRUEVIEW";
    
    /**
     * Conversion report type.
     */
    public static final String CONVERSION = "CONVERSION";
    
    /**
     * Set of all supported report types.
     */
    public static final Set<String> SUPPORTED_REPORT_TYPES = Set.of(
        IDF1, IDF2, IDF3, IDF4, IDF5, DEEPER, GEO, URL, DEVICE, PMP, TRUEVIEW, CONVERSION
    );
    
    // Script Type Constants
    
    /**
     * Automatic script execution type.
     */
    public static final String SCRIPT_TYPE_AUTO = "AUTO";
    
    /**
     * Manual script execution type.
     */
    public static final String SCRIPT_TYPE_MANUAL = "MANUAL";
    
    /**
     * Set of valid script types.
     */
    public static final Set<String> VALID_SCRIPT_TYPES = Set.of(SCRIPT_TYPE_AUTO, SCRIPT_TYPE_MANUAL);
    
    // Template ID Constants
    
    /**
     * Template ID for IDF1 and IDF2 reports.
     */
    public static final int IDF1_AND_IDF2_TEMPLATEID = 2479365;
    
    /**
     * Template ID for IDF3 and IDF4 reports.
     */
    public static final int IDF3_AND_IDF4_TEMPLATEID = 1400095;
    
    /**
     * Template ID for deeper PMP reports.
     */
    public static final int DEEPER_PMP_TEMPLATEID = 1451784;
    
    /**
     * Template ID for deeper device reports.
     */
    public static final int DEEPER_DEVICE_TEMPLATEID = 1451793;
    
    /**
     * Template ID for deeper URL reports.
     */
    public static final int DEEPER_URL_TEMPLATEID = 1463697;
    
    /**
     * Template ID for deeper geographic reports.
     */
    public static final int DEEPER_GEO_TEMPLATEID = 1423104;
    
    // GEICO-specific Template IDs
    
    /**
     * GEICO-specific template ID for IDF1 and IDF2 reports.
     */
    public static final int IDF1_AND_IDF2_TEMPLATEID_GEICO = 1002000;
    
    /**
     * GEICO-specific template ID for IDF3 and IDF4 reports.
     */
    public static final int IDF3_AND_IDF4_TEMPLATEID_GEICO = 1400095;
    
    /**
     * GEICO-specific template ID for deeper PMP reports.
     */
    public static final int DEEPER_PMP_TEMPLATEID_GEICO = 1451784;
    
    /**
     * GEICO-specific template ID for deeper device reports.
     */
    public static final int DEEPER_DEVICE_TEMPLATEID_GEICO = 1451793;
    
    /**
     * GEICO-specific template ID for deeper URL reports.
     */
    public static final int DEEPER_URL_TEMPLATEID_GEICO = 1463697;
    
    /**
     * GEICO-specific template ID for deeper geographic reports.
     */
    public static final int DEEPER_GEO_TEMPLATEID_GEICO = 1423104;
    
    /**
     * Checks if a report type is supported.
     * 
     * @param reportType the report type to check
     * @return true if the report type is supported
     */
    public static boolean isSupportedReportType(String reportType) {
        return SUPPORTED_REPORT_TYPES.contains(reportType);
    }
    
    /**
     * Checks if a script type is valid.
     * 
     * @param scriptType the script type to check
     * @return true if the script type is valid
     */
    public static boolean isValidScriptType(String scriptType) {
        return VALID_SCRIPT_TYPES.contains(scriptType);
    }
}
