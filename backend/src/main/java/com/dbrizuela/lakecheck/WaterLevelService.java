package com.dbrizuela.lakecheck;

import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import org.slf4j.Logger;

//service class that handles the updating of lake levels
@Service
public class WaterLevelService {

    //logger to keep track
    private static final Logger log = LoggerFactory.getLogger(WaterLevelService.class);

    //needs LakeRepo for the lakeId, needs UsgsClient to call the API, and Water Repo to update it
    private final LakeRepository lakeRepository;
    private final UsgsClient usgsClient;
    private final WaterLevelReadingRepository waterLevelReadingRepository;


    //constructor that SpringBoot fills
    public WaterLevelService(LakeRepository lakeRepository, UsgsClient usgsClient, WaterLevelReadingRepository waterLevelReadingRepository){

        this.lakeRepository = lakeRepository;
        this.waterLevelReadingRepository =waterLevelReadingRepository;
        this.usgsClient = usgsClient;

    }

    //logic for the actual updating scheduled every 30 min since USGS API updates every ~25
    @Scheduled(fixedRate = 1800000)
    public void updateWaterLevels(){


        //get all the lakes
        List<Lake> lakes = lakeRepository.findAll();

        //succesful saves
        int saved = 0;

        //for every lake (get the usgs id and search for that in the API and then update that in the DB)
        for(Lake lake:lakes){
            //wrap it in a try catch block in case any fail
            try{
                Long lakeId = lake.getId();
                String usgsId = lake.getUsgsId();

                //get the response from the API
                UsgsApiResponse response = usgsClient.getLatestLevels(usgsId);

                if(response == null){
                    log.warn("No data for {}", lake.getName());
                    continue;
                }

                //get the nested response for time
                List<UsgsApiResponse.Feature> features = response.features();

                //check if it is empty or null and skip it
                if(features == null || features.isEmpty()){
                    //log which one failed
                    log.warn("No data for {}", lake.getName());
                    continue;
                }

                Instant measuredAt = features.getFirst().properties().time();
                BigDecimal value = features.getFirst().properties().value();

                //update the DB
                saved += waterLevelReadingRepository.insertIfNew(measuredAt, lakeId, value);
            }catch (Exception e){
                log.warn("Failed to update {}: {}", lake.getName(), e.getMessage());
            }

        }
        log.info("Saved {} new readings", saved);
    }
}
