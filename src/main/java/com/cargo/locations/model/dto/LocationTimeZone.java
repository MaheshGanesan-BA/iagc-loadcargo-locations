
package com.cargo.locations.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;
import lombok.Data;

import java.util.List;


@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LocationTimeZone {

    @JsonProperty("LocationIdentifier")
    protected LocationIdentifier LocationIdentifier;

    @JsonProperty("TimeZoneInformation")
    protected List<TimeZoneInformation> TimeZoneInformation;

}
