package com.dbrizuela.lakecheck;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

//unlayer features[]->properties-> time, value
@JsonIgnoreProperties(ignoreUnknown = true)
//grab the top layer which is a list of features
public record UsgsApiResponse(
        List<Feature> features
) {

    //features we only care about (the properties object) So Feature is made of properties
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Feature(Properties properties){

        //inside the last layer we only care about the time and value which are no longer nested
        @JsonIgnoreProperties(ignoreUnknown = true)
        public record Properties(Instant time, BigDecimal value){

        }

    }
}
