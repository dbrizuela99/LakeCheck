package com.dbrizuela.lakecheck;

import java.math.BigDecimal;
import java.time.Instant;

public record LakeResponse(Long id, String name, BigDecimal latitude, BigDecimal longitude,
                           BigDecimal normalLevel, BigDecimal currentLevel, Instant measuredAt) {
}
