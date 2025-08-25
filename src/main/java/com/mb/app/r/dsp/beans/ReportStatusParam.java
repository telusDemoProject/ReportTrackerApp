package com.mb.app.r.dsp.beans;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * Model to hold the Report Status Param data
 * {@link com.mb.app.r.dsp.beans.ReportStatusParam}. functionality
 * 
 * @author altaftelus
 *
 */

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ReportStatusParam {
	@JsonProperty("ExecutionSpansStartDate")
	private String executionSpansStartDate;
	@JsonProperty("ExecutionSpansEndDate")
	private String executionSpansEndDate;
	@JsonProperty("ReportScheduleIds")
	private List<String> reportScheduleIds;
	@JsonProperty("PageStartIndex")
	private int pageStartIndex;
	@JsonProperty("PartnerIds")
	List<String> partnerIds;
	@JsonProperty("PageSize")
	private int pageSize;
}
