package com.mb.app.r.dsp.beans;

import java.util.List;

import lombok.Data;
import lombok.EqualsAndHashCode;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * Model to hold the Response result
 * {@link com.mb.app.r.dsp.beans.Result}. functionality
 * 
 * @author gsingh5
 *
 */

@Data
@EqualsAndHashCode(callSuper = false)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
"ReportExecutionId",
"ReportExecutionState",
"LastStateChangeUTC",
"DisabledReason",
"Timezone",
"ReportStartDateInclusive",
"ReportEndDateExclusive",
"ReportScheduleId",
"ReportScheduleName",
"ReportDeliveries"
})
public class Result {

@JsonProperty("ReportExecutionId")
private Integer reportExecutionId;
@JsonProperty("ReportExecutionState")
private String reportExecutionState;
@JsonProperty("LastStateChangeUTC")
private String lastStateChangeUTC;
@JsonProperty("DisabledReason")
private String disabledReason;
@JsonProperty("Timezone")
private String timezone;
@JsonProperty("ReportStartDateInclusive")
private String reportStartDateInclusive;
@JsonProperty("ReportEndDateExclusive")
private String reportEndDateExclusive;
@JsonProperty("ReportScheduleId")
private Integer reportScheduleId;
@JsonProperty("ReportScheduleName")
private String reportScheduleName;
@JsonProperty("ReportDeliveries")
private List<ReportDelivery> reportDeliveries = null;
}