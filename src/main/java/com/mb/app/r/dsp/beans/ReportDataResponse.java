package com.mb.app.r.dsp.beans;

import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * Model to hold the Body part of the response data
 * {@link com.mb.app.r.dsp.beans.ReportDataResponse}. functionality
 * 
 * @author jsharma
 *
 */
@Data
@EqualsAndHashCode(callSuper = false)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
"Result",
"ResultCount",
"TotalFilteredCount"
})
public class ReportDataResponse {

@JsonProperty("Result")
private List<Result> result = null;
@JsonProperty("ResultCount")
private Integer resultCount;
@JsonProperty("TotalFilteredCount")
private Integer totalFilteredCount;
}
