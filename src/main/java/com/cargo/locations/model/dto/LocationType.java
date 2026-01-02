
package com.cargo.locations.model.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;

public enum LocationType {

    CITY("City"),
    COUNTRY("Country"),
    COUNTY("County"),
    FACILITY("Facility"),
    GEOGRAPHICAL_AREA("GeographicalArea"),
    STATE("State"),
    STATION("Station"),
    TERMINAL("Terminal"),
    TERRITORY("Territory");

    private final String value;

    LocationType(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static LocationType fromValue(String value) {
        for (LocationType type : LocationType.values()) {
            if (type.value.equalsIgnoreCase(value)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown LocationType: " + value);
    }
}