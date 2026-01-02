
package com.cargo.locations.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.xml.bind.annotation.*;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LocationIdentifier {

    @JsonProperty("LocationType")
    protected LocationType LocationType;

    @JsonProperty("LocationName")
    protected String LocationName;

    @JsonProperty("LocationCode")
    protected String LocationCode;

}
