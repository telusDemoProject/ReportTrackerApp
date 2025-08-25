package com.mb.app.r.dsp.beans;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * Model to hold the Schedule Response data {@link com.mb.app.r.dsp.beans.ScheduleResponse}.
 * functionality
 * 
 * @author jsharma
 *
 */

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ScheduleResponse {
	@JsonProperty("ReportScheduleId")
	private int reportScheduleId;
	@JsonProperty("ReportScheduleName")
	private String reportScheduleName;
	@JsonProperty("ReportTemplateId")
	private int reportTemplateId;
	@JsonProperty("ReportFileFormat")
	private String reportFileFormat;
	@JsonProperty("PartnerFilters")
	private List<String> partnerFilters;
	@JsonProperty("ReportDateRange")
	private String reportDateRange;
	@JsonProperty("TimeZone")
	private String timeZone;
	@JsonProperty("ReportDateFormat")
	private String reportDateFormat;
	@JsonProperty("ReportNumericFormat")
	private String reportNumericFormat;
	@JsonProperty("IncludeHeaders")
	private boolean includeHeaders;
	@JsonProperty("LookbackDays")
	private int lookbackDays;
	@JsonProperty("ReportFrequency")
	private String reportFrequency;
	@JsonProperty("ScheduleStartDate")
	private String scheduleStartDate;
	@JsonProperty("ReportStartDateInclusive")
	private String reportStartDateInclusive;
	@JsonProperty("ReportEndDateExclusive")
	private String reportEndDateExclusive;
}
