
package com.cargo.locations.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import javax.xml.datatype.XMLGregorianCalendar;


@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LocationDetails {

    @JsonProperty("DateTime")
    protected XMLGregorianCalendar DateTime;

    @JsonProperty("FromLocation")
    protected Location FromLocation;

    @JsonProperty("ToLocation")
    protected Location ToLocation;

    @JsonProperty("Extension")
    protected ExtensionType Extension;

    @JsonProperty("DaylightSavingTime")
    protected Boolean DaylightSavingTime;

}
