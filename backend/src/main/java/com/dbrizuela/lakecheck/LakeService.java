package com.dbrizuela.lakecheck;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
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


    //method for creating a LakeResponse from Lake and WaterLevelReading
    private LakeResponse toResponse(Lake lake){

        //use the derrived query and grab that reading
        Optional<WaterLevelReading> reading = waterLevelReadingRepository.findFirstByLakeOrderByMeasuredAtDesc(lake);

        //check if is else make it null
        WaterLevelReading waterLevelReading = reading.orElse(null);

        //grab the readings
        BigDecimal currentLevel = (waterLevelReading != null) ? waterLevelReading.getValue() : null;
        Instant measuredAt = (waterLevelReading != null) ? waterLevelReading.getMeasuredAt() : null;

        //now that we have the reading and the lake we can make a response so combine it
        return new LakeResponse(lake.getId(), lake.getName(), lake.getLatitude(),
                lake.getLongitude(), lake.getNormalLevel(), currentLevel, measuredAt);
    }

    private Lake findLakeOrThrow(Long id){

        //get the lake from the id (check if the id is existing to throw)
        Optional<Lake> lakeResponse = lakeRepository.findById(id);

        //if it is empty throw 404 (not found) so that the controller shows it or return the lake
        return lakeResponse.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Lake was not found by that ID"));
    }

    //method for returning all the lakes and their values
    public List<LakeResponse> getAllLakes(){

        //first get all the lakes
        List<Lake> lakes = lakeRepository.findAll();

        List<LakeResponse> responses = new ArrayList<>();

        //for each lake get its measured value and time from the water repo
        for(Lake lake: lakes){

            responses.add(toResponse(lake));
        }

        return  responses;
    }

    //method to get one specific lake
    public LakeResponse getLakeById(Long id){

        //if it is empty throw 404 (not found) so that the controller shows it
        Lake lake = findLakeOrThrow(id);

        //since it is valid now just get the response and return it
        return toResponse(lake);

    }

    //method/logic for finding the readings of a lake
    public List<ReadingResponse> getReadings(Long id){

        List<ReadingResponse> responses = new ArrayList<>();

        Lake lake = findLakeOrThrow(id);

        // for the query we want all the data for the last 30 days
        Instant since = Instant.now().minus(30, ChronoUnit.DAYS);

        List<WaterLevelReading> readingValues = waterLevelReadingRepository.findAllByLakeAndMeasuredAtAfterOrderByMeasuredAtAsc(lake, since);

        //now loop through all values and add them to the response
        for(WaterLevelReading reading: readingValues){
            responses.add(new ReadingResponse(reading.getValue(), reading.getMeasuredAt()));
        }

        return  responses;
    }
}
