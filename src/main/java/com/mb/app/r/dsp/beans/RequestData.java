package com.mb.app.r.dsp.beans;

import java.util.List;
import java.util.Set;
import java.util.Optional;
import java.util.stream.Stream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import lombok.Data;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

/**
 * Model to hold API request parameters and configuration data.
 * <p>
 * This class encapsulates all the parameters needed for API requests including
 * date ranges, file information, market configuration, and processing options.
 * </p>
 * 
 * @author jsharma
 * @version 2.0
 * @since 1.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RequestData {

    /**
     * Start date for the report request in string format.
     */
    private String startDate;
    
    /**
     * End date for the report request in string format.
     */
    private String endDate;
    
    /**
     * Parameter type for the request.
     */
    private String paramType;
    
    /**
     * File type for the report output.
     */
    private String fileType;
    
    /**
     * Name of the file to be processed or generated.
     */
    private String fileName;
    
    /**
     * Market code identifier.
     */
    private String marketCode;
    
    /**
     * Report data content or identifier.
     */
    private String reportData;
    
    /**
     * Campaign identifier for the request.
     */
    private Integer campaignId;
    
    /**
     * Market-specific configuration bean.
     */
    private MarketBean marketBean;
    
    /**
     * Authentication token for API access.
     */
    private String token;
    
    /**
     * Set of already downloaded file names.
     */
    private Set<String> downloadedfiles;
    
    /**
     * Flag indicating if partner data is available.
     */
    private boolean isPartnerAvailable;
    
    /**
     * Type of script to be executed.
     */
    private String scriptType;
    
    /**
     * List of schedule identifiers.
     */
    private List<Integer> scheduleIds;
    
    /**
     * Parses the start date string to LocalDate.
     * 
     * @return Optional containing LocalDate, empty if startDate is null or invalid
     */
    public Optional<LocalDate> getStartDateAsLocalDate() {
        return parseDate(startDate);
    }
    
    /**
     * Parses the end date string to LocalDate.
     * 
     * @return Optional containing LocalDate, empty if endDate is null or invalid
     */
    public Optional<LocalDate> getEndDateAsLocalDate() {
        return parseDate(endDate);
    }
    
    /**
     * Gets the campaign ID as an Optional.
     * 
     * @return Optional containing campaign ID, empty if null
     */
    public Optional<Integer> getCampaignIdOptional() {
        return Optional.ofNullable(campaignId);
    }
    
    /**
     * Gets the market bean as an Optional.
     * 
     * @return Optional containing MarketBean, empty if null
     */
    public Optional<MarketBean> getMarketBeanOptional() {
        return Optional.ofNullable(marketBean);
    }
    
    /**
     * Gets the authentication token as an Optional.
     * 
     * @return Optional containing token, empty if null or blank
     */
    public Optional<String> getTokenOptional() {
        return Optional.ofNullable(token)
                .filter(t -> !t.isBlank());
    }
    
    /**
     * Gets schedule IDs as a stream.
     * 
     * @return Stream of schedule IDs, empty stream if scheduleIds is null
     */
    public Stream<Integer> getScheduleIdsStream() {
        return Optional.ofNullable(scheduleIds)
                .map(List::stream)
                .orElse(Stream.empty());
    }
    
    /**
     * Gets downloaded files as a stream.
     * 
     * @return Stream of downloaded file names, empty stream if downloadedfiles is null
     */
    public Stream<String> getDownloadedFilesStream() {
        return Optional.ofNullable(downloadedfiles)
                .map(Set::stream)
                .orElse(Stream.empty());
    }
    
    /**
     * Checks if a file has already been downloaded.
     * 
     * @param fileName the file name to check
     * @return true if the file has been downloaded
     */
    public boolean isFileDownloaded(String fileName) {
        return getDownloadedFilesStream()
                .anyMatch(file -> file.equals(fileName));
    }
    
    /**
     * Validates if the date range is valid (start date before end date).
     * 
     * @return true if both dates are present and start date is before end date
     */
    public boolean isValidDateRange() {
        Optional<LocalDate> start = getStartDateAsLocalDate();
        Optional<LocalDate> end = getEndDateAsLocalDate();
        
        return start.isPresent() && end.isPresent() && 
               start.get().isBefore(end.get());
    }
    
    /**
     * Helper method to parse date strings with multiple formats.
     * 
     * @param dateStr the date string to parse
     * @return Optional containing LocalDate, empty if parsing fails
     */
    private Optional<LocalDate> parseDate(String dateStr) {
        if (dateStr == null || dateStr.isBlank()) {
            return Optional.empty();
        }
        
        DateTimeFormatter[] formatters = {
            DateTimeFormatter.ofPattern("yyyy-MM-dd"),
            DateTimeFormatter.ofPattern("MM/dd/yyyy"),
            DateTimeFormatter.ofPattern("dd-MM-yyyy")
        };
        
        return Stream.of(formatters)
                .map(formatter -> {
                    try {
                        return LocalDate.parse(dateStr, formatter);
                    } catch (DateTimeParseException e) {
                        return null;
                    }
                })
                .filter(date -> date != null)
                .findFirst();
    }
}
