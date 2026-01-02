
package com.cargo.locations.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.xml.bind.annotation.*;
import lombok.Data;

import javax.xml.datatype.XMLGregorianCalendar;
import java.math.BigInteger;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CalendarDate {

    @JsonProperty("CalendarDate")
    protected XMLGregorianCalendar calendarDate;

    @JsonProperty("DateCommentText")
    protected String DateCommentText;

    @JsonProperty("DayOfMonthNumber")
    protected BigInteger DayOfMonthNumber;

    @JsonProperty("DayOfYearNumber")
    protected BigInteger DayOfYearNumber;

    @JsonProperty("JulianDayNumber")
    protected BigInteger JulianDayNumber;

}
