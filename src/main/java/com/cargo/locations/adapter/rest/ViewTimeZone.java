package com.cargo.locations.adapter.rest;

import com.cargo.locations.model.dto.ViewTimeZoneDetailsRequest;
import com.cargo.locations.model.dto.ViewTimeZoneDetailsResponse;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ViewTimeZone {

    private RestTemplate restTemplate;

    private static final String EXTERNAL_URL =
            "https://a0476090-f87e-4fcf-826b-48fba6ee8ec3.mock.pstmn.io/viewtimezonedetails";

    public ViewTimeZone(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public void ViewTimeZone(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }


    public ViewTimeZoneDetailsResponse fetchTimeZoneDetails(ViewTimeZoneDetailsRequest request) throws Exception {
        ViewTimeZoneDetailsResponse viewTimeZoneDetailsResponse = restTemplate.postForObject(
                EXTERNAL_URL,
                request,
                ViewTimeZoneDetailsResponse.class
        );
        //ObjectMapper mapper = new ObjectMapper();
       // mapper.enable(DeserializationFeature.UNWRAP_ROOT_VALUE);
        //return mapper.readValue(rawResponse, ViewTimeZoneDetailsResponse.class);
        return viewTimeZoneDetailsResponse;
    }

}