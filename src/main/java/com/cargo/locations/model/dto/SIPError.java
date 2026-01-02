
package com.cargo.locations.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import javax.xml.datatype.XMLGregorianCalendar;


@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SIPError {

    @JsonProperty("ErrorCode")
    protected String ErrorCode;

    @JsonProperty("SupplementaryInfo")
    protected String SupplementaryInfo;

    @JsonProperty("TimeStamp")
    protected XMLGregorianCalendar TimeStamp;

    @JsonProperty("UUID")
    protected String UUID;

}
