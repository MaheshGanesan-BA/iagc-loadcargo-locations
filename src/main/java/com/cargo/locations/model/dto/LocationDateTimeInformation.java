
package com.cargo.locations.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Data;


@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LocationDateTimeInformation {

    @JsonProperty("FromLocationDateTime")
    protected LocationDateTime FromLocationDateTime;

    @JsonProperty("ToLocationDateTime")
    protected LocationDateTime ToLocationDateTime;

    @JsonProperty("Extension")
    protected ExtensionType Extension;

}
