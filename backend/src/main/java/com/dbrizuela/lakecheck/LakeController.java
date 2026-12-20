package com.dbrizuela.lakecheck;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class LakeController {

    //the repo to talk to the DB
    private final LakeRepository lakeRepository;

    //let springboot initialize the repo
    public LakeController(LakeRepository lakeRepository){
        this.lakeRepository = lakeRepository;
    }

    @GetMapping("/api/lakes")
    public List<LakeResponse> getLakes(){

        //get the lakes from the Lake table using the repo
        List<Lake> lakes = lakeRepository.findAll();

        //now make each lake into a lake response
        List<LakeResponse> responses = new ArrayList<>();
        for(Lake lake:lakes){
            responses.add(new LakeResponse(lake.getId(), lake.getName(), lake.getLatitude(), lake.getLongitude(),
                    lake.getNormalLevel()));
        }

        return responses;

    }
}
