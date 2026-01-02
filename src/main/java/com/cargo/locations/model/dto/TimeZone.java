
package com.cargo.locations.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;
import lombok.Data;

import java.math.BigInteger;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TimeZone {

    @JsonProperty("TimeZoneCode")
    protected String TimeZoneCode;

    @JsonProperty("TimeZoneName")
    protected String TimeZoneName;

    @JsonProperty("DSTIndicator")
    protected boolean DSTIndicator;

    @JsonProperty("UTCOffset")
    protected BigInteger UTCOffset;

}
