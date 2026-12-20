package com.dbrizuela.lakecheck;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;

//class for the water_level_reading table
@Entity
public class WaterLevelReading {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //TIMESTAMPTZ maps to Instant
    private Instant measuredAt;

    //make the actual link from Lake, to an actual object so all the attributes are there when needed ONLY, joined to lake_id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lake_id")
    private Lake lake;
    private BigDecimal value;


    protected WaterLevelReading(){

    }

    public Long getId() {
        return id;
    }

    public Instant getMeasuredAt() {
        return measuredAt;
    }

    public Lake getLake() {
        return lake;
    }

    public BigDecimal getValue() {
        return value;
    }
}
