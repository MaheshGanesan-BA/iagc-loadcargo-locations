
package com.cargo.locations.model.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import javax.xml.datatype.XMLGregorianCalendar;
import java.util.TimeZone;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LocationDateTime {

    @JsonProperty("DateTime")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    protected XMLGregorianCalendar DateTime;

    @JsonProperty("Location")
    protected Location Location;

    @JsonProperty("TimeZone")
    protected TimeZone TimeZone;

    @JsonProperty("Extension")
    protected ExtensionType Extension;

    @JsonProperty("DaylightSavingTime")
    protected Boolean DaylightSavingTime;

}
