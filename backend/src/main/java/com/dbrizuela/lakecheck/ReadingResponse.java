package com.dbrizuela.lakecheck;

import java.math.BigDecimal;
import java.time.Instant;

//record to hold the data that the trends will hold
public record ReadingResponse(BigDecimal value, Instant measuredAt) {

}
