package com.dbrizuela.lakecheck;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class UsgsClient {

    //initiate the RestClient since interface cannot be initiated
    private final RestClient restClient;

    //constructor
    public UsgsClient(){
        this.restClient = RestClient.builder()
                .baseUrl("https://api.waterdata.usgs.gov")
                .build();
    }

    //actual api declaration
    public UsgsApiResponse getLatestLevels(String usgsId){

        return restClient.get().uri("/ogcapi/v1/collections/latest-continuous/items?monitoring_location_id=" +
                "USGS-{usgsId}&parameter_code=62614&f=json", usgsId)
                .retrieve()
                .body(UsgsApiResponse.class);
    }
}
