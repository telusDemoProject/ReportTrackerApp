package com.mb.app.r.dsp.beans;

import lombok.Data;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Stream;
import java.time.ZoneId;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Model to hold market-wise configuration data.
 * <p>
 * This class represents market-specific settings including partner information,
 * timezone configuration, and various metric mappings for different report types.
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
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MarketBean {

    /**
     * The timezone identifier for this market.
     */
    private String timeZone;
    
    /**
     * Primary partner identifier.
     */
    private String partnerId;
    
    /**
     * List of all partner identifiers associated with this market.
     */
    private List<String> partnerIds;
    
    /**
     * File prefix used for deeper report files.
     */
    private String deeperFilePrefix;
    
    /**
     * Device suffix used for deeper report files.
     */
    private String deeperDeviceSuffix;
    
    /**
     * F002 report type metric mappings.
     */
    @JsonProperty("F002")
    private Map<String, Integer> f002;
    
    /**
     * F004 report type metric mappings.
     */
    @JsonProperty("F004")
    private Map<String, Integer> f004;
    
    /**
     * F005 report type metric mappings.
     */
    @JsonProperty("F005")
    private Map<String, Integer> f005;
    
    /**
     * PMP (Private Marketplace) metric mappings.
     */
    @JsonProperty("PMP")
    private Map<String, Integer> pmp;
    
    /**
     * Device-specific metric mappings.
     */
    @JsonProperty("DEVICE")
    private Map<String, Integer> device;
    
    /**
     * Geographic metric mappings.
     */
    @JsonProperty("GEO")
    private Map<String, Integer> geo;
    
    /**
     * URL-specific metric mappings.
     */
    @JsonProperty("URL")
    private Map<String, Integer> url;
    
    /**
     * Gets the timezone as a ZoneId.
     * 
     * @return Optional containing ZoneId, empty if timezone is null or invalid
     */
    public Optional<ZoneId> getTimeZoneId() {
        return Optional.ofNullable(timeZone)
                .filter(tz -> !tz.isBlank())
                .map(tz -> {
                    try {
                        return ZoneId.of(tz);
                    } catch (Exception e) {
                        return null;
                    }
                })
                .filter(zoneId -> zoneId != null);
    }
    
    /**
     * Gets all partner IDs as a stream.
     * 
     * @return Stream of partner IDs, empty stream if partnerIds is null
     */
    public Stream<String> getPartnerIdsStream() {
        return Optional.ofNullable(partnerIds)
                .map(List::stream)
                .orElse(Stream.empty());
    }
    
    /**
     * Checks if a specific partner ID exists in the partner list.
     * 
     * @param partnerId the partner ID to check
     * @return true if the partner ID exists in the list
     */
    public boolean hasPartnerId(String partnerId) {
        return getPartnerIdsStream()
                .anyMatch(id -> id.equals(partnerId));
    }
    
    /**
     * Gets the total count of all metrics across all mapping types.
     * 
     * @return total count of metrics
     */
    public long getTotalMetricCount() {
        return Stream.of(f002, f004, f005, pmp, device, geo, url)
                .filter(map -> map != null)
                .mapToLong(map -> map.values().stream().mapToInt(Integer::intValue).sum())
                .sum();
    }
}
