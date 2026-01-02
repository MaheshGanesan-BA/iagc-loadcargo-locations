
package com.cargo.locations.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;



@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Errors {

    @JsonProperty(value = "SIPError", required = true)
    private List<SIPError> SIPError;

}
