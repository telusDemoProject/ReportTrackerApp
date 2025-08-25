package com.mb.app.r.dsp.beans;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Model to hold the Body part of the response data
 * {@link com.mb.app.r.dsp.beans.ReportScheduleResponse}. functionality
 * 
 * @author jsharma
 *
 */
@Data
@EqualsAndHashCode(callSuper = false)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ReportScheduleResponse {
	@JsonProperty("ReportScheduleId")
	private int reportScheduleId;
	@JsonProperty("ReportScheduleName")
	private String reportScheduleName;
	@JsonProperty("RequestedByUserName")
	private String requestedByUserName;
	@JsonProperty("CreationDateUtc")
	private String creationDateUtc;
	@JsonProperty("ReportTemplateId")
	private int reportTemplateId;
	@JsonProperty("IsCompleted")
	private boolean isCompleted;
	@JsonProperty("ReportScheduleStatus")
	private String reportScheduleStatus;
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
	@JsonProperty("ReportFrequency")
	private String reportFrequency;
	@JsonProperty("ScheduleStartDate")
	private String scheduleStartDate;
	@JsonProperty("ReportStartDateInclusive")
	private String reportStartDateInclusive;
	@JsonProperty("ReportEndDateExclusive")
	private String reportEndDateExclusive;
	@JsonProperty("EmailAddresses")
	private List<String> EmailAddresses;
}