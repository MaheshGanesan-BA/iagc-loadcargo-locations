package com.cargo.locations.service;

import com.cargo.locations.adapter.rest.ViewTimeZone;
import com.cargo.locations.model.dto.*;
import com.cargo.locations.adapter.db.ViewTimeZoneDbAdapter; // adjust class name as needed

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.UnknownContentTypeException;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import java.math.BigDecimal;
import java.math.BigInteger;

import javax.xml.datatype.Duration;
import java.util.List;

@Service
@Slf4j
public class ViewTimeZoneDetailsService {

    private final ViewTimeZone adapter;
    private ViewTimeZoneDbAdapter dbAdapter = null;


    public ViewTimeZoneDetailsService(ViewTimeZone adapter) {
        this.adapter = adapter;
        this.dbAdapter = dbAdapter;

    }

/*
    DECLARE
    rc1 SYS_REFCURSOR;
    rc2 SYS_REFCURSOR;
    rc3 SYS_REFCURSOR;
    BEGIN
    RDU_LOC_IMP.VIEW_TIMEZONE_DETAILS(
            'STATION',
            'LHR',
            'London Heathrow',
            '20250101',
    rc1,
    rc2,
    rc3
    );

    DBMS_SQL.RETURN_RESULT(rc1);
    DBMS_SQL.RETURN_RESULT(rc2);
    DBMS_SQL.RETURN_RESULT(rc3);
    END;
*/


    public ViewTimeZoneDetailsResponse processDateAndTime(ViewTimeZoneDetailsRequest viewTimeZoneDetailsRequest) throws DatatypeConfigurationException {



        // Call the stored procedure via dbAdapter
        ViewTimeZoneDetailsResponse viewTimeZoneDetailsResponse = dbAdapter.callStoredProcedure(viewTimeZoneDetailsRequest);
        return viewTimeZoneDetailsResponse;


            // 4. Return response

    }


}