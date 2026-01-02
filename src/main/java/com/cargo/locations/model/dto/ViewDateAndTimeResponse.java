
package com.cargo.locations.model.dto;


import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonRootName;
import lombok.Data;

import java.util.List;


@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonRootName(value = "ViewDateAndTimeRequest")
public class ViewDateAndTimeResponse {

    @JsonProperty("Errors")
    private Errors Errors;

    @JsonProperty("LocationDateTimeInformation")
    private List<LocationDateTimeInformation> LocationDateTimeInformation;

}
