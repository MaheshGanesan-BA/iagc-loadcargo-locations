package com.cargo.locations.adapter.db;

import com.cargo.locations.model.dto.ViewTimeZoneDetailsRequest;
import com.cargo.locations.model.dto.ViewTimeZoneDetailsResponse;
import com.iagcargo.loadcargo.database.registry.DataSourceRegistry;
import com.iagcargo.loadcargo.database.service.DatabaseService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.SpringApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ViewTimeZoneDbAdapter {


 private final DatabaseService databaseService;



    @Autowired
    public ViewTimeZoneDbAdapter(DatabaseService databaseService) {
        this.databaseService = databaseService;
    }

    public ViewTimeZoneDetailsResponse callStoredProcedure(ViewTimeZoneDetailsRequest request) {
        // Example: Call a stored procedure and map result to DTO
        // Adjust SQL and mapping as per your procedure and DTO
        //String sql = "CALL your_stored_procedure_name(?, ?)";
        List<ViewTimeZoneDetailsResponse> results = List.of();

                var operation = databaseService.using("SIPDB")
                .storedProc("LOCATIONS.VIEW_TIMEZONE_DETAILS")
                .in("i_locationTypeCD", request.getTimeZoneQuery().getFirst().getLocationIdentifier().getLocationType().getValue())
                .in("i_locationCode", request.getTimeZoneQuery().getFirst().getLocationIdentifier().getLocationCode())
                .in("i_locationName", null) // Assuming location name is not provided
                .in("i_date", request.getTimeZoneQuery().getFirst().getCalendarDate().getCalendarDate().toString())
                .out("o_locationHistoryresult",java.sql.Types.REF_CURSOR)
                .out("o_timezoneName", java.sql.Types.REF_CURSOR)
                .out("o_timezoneResult", java.sql.Types.REF_CURSOR);

            var result = operation.execute();

        // Return the first result or handle as needed
        return (ViewTimeZoneDetailsResponse) results;
    }
}