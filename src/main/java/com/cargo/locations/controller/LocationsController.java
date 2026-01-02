package com.cargo.locations.controller;

import com.cargo.locations.model.dto.ViewTimeZoneDetailsRequest;
import com.cargo.locations.model.dto.ViewTimeZoneDetailsResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.cargo.locations.service.ViewTimeZoneDetailsService;

@Slf4j
@RestController
@RequestMapping("/v1/locations")
@RequiredArgsConstructor
public class LocationsController {

    private final ViewTimeZoneDetailsService service;


    @GetMapping("/health")
    public String health() {
        return "Service cargo-locations is UP";
    }

    @PostMapping("/viewtimezonedetails")
    public ResponseEntity<ViewTimeZoneDetailsResponse> viewTimeZoneDetails(@RequestBody ViewTimeZoneDetailsRequest viewTimeZoneDetailsRequest) {
        log.info("Request Message: " + viewTimeZoneDetailsRequest.toString());
        try{
            ViewTimeZoneDetailsResponse viewTimeZoneDetailsResponse = service.processDateAndTime(viewTimeZoneDetailsRequest);
            return ResponseEntity.ok(viewTimeZoneDetailsResponse);
        } catch (javax.xml.datatype.DatatypeConfigurationException e) {
            log.error("Error processing date and time", e);
            return ResponseEntity.status(500).build();
        }
    }
}
