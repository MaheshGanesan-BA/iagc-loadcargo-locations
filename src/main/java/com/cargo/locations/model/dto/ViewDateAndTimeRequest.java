
package com.cargo.locations.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonRootName;
import lombok.Data;

import java.util.List;


@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonRootName("ViewDateAndTimeRequest")
public class ViewDateAndTimeRequest {


    @JsonProperty("LocationDetails")
    private List<LocationDetails> LocationDetails;

}
