package com.dbrizuela.lakecheck;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

//service class where the logic of the lake response live
@Service
public class LakeService {

    //inject the repos
    private final LakeRepository lakeRepository;
    private final WaterLevelReadingRepository waterLevelReadingRepository;


    //constructor that springboot fills
    public LakeService(LakeRepository lakeRepository,WaterLevelReadingRepository waterLevelReadingRepository ){
        this.lakeRepository = lakeRepository;
        this.waterLevelReadingRepository = waterLevelReadingRepository;
    }

    //method for returning all the lakes and their values
    public List<LakeResponse> getAllLakes(){

        //first get all the lakes
        List<Lake> lakes = lakeRepository.findAll();

        List<LakeResponse> responses = new ArrayList<>();

        //for each lake get its measured value and time from the water repo
        for(Lake lake: lakes){

            //use the derrived query and grab that reading
            Optional<WaterLevelReading> reading = waterLevelReadingRepository.findFirstByLakeOrderByMeasuredAtDesc(lake);

            //make sure the values are not null for that lake
            WaterLevelReading latest = reading.orElse(null);

            BigDecimal currentLevel = (latest != null) ? latest.getValue() : null;
            Instant measuredAt = (latest != null) ? latest.getMeasuredAt() : null;

            //now that we have the reading and the lake we can make a response
            //make sure that we .orElse(null) so if no readings we get null instead of a crash
            responses.add(new LakeResponse(lake.getId(), lake.getName(), lake.getLatitude(),
                    lake.getLongitude(), lake.getNormalLevel(), currentLevel, measuredAt));
        }

        return  responses;

    }
}
