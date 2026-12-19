package com.dbrizuela.lakecheck;

import java.math.BigDecimal;

public record LakeResponse(Long id, String name, BigDecimal latitude, BigDecimal longitude, BigDecimal normalLevel) {
}
