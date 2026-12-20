package com.dbrizuela.lakecheck;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.math.BigDecimal;

//lake entity class that matches the lake table (this makes the rows into java objects)
@Entity
public class Lake {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private String usgsId;
    private BigDecimal normalLevel;

    protected Lake(){

    }

    //getters and setters


    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getLatitude() {
        return latitude;
    }


    public BigDecimal getLongitude() {
        return longitude;
    }



    public String getUsgsId() {
        return usgsId;
    }


    public BigDecimal getNormalLevel() {
        return normalLevel;
    }

}
