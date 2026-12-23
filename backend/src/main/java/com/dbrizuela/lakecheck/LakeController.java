package com.dbrizuela.lakecheck;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class LakeController {

    //inject the service
    LakeService lakeService;

    //constructor that spring will autofill
    public LakeController(LakeService lakeService){
        this.lakeService = lakeService;
    }


    @GetMapping("/api/lakes")
    public List<LakeResponse> getLakes(){
        //now only call the service method since all logic lives in there
        return lakeService.getAllLakes();
    }

    //method for grabbing lakes by ID pathvariable id
    @GetMapping("/api/lakes/{id}")
    public LakeResponse getLakeById(@PathVariable Long id){

        return lakeService.getLakeById(id);
    }

    //method for getting 30-day readings of a lake
    @GetMapping("/api/lakes/{id}/readings")
    public List<ReadingResponse> getReadings(@PathVariable Long id){

        return lakeService.getReadings(id);
    }
}
