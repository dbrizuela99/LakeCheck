package com.dbrizuela.lakecheck;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class LakeController {

    @GetMapping("/api/lakes")
    public List<Lake> getLakes(){

        return List.of(new Lake("Lewisville", "08052800"), new Lake("Grapevine", "08054500"),
                new Lake("Ray Roberts", "08051100"), new Lake("Lavon", "08060500"),
                new Lake("Ray Hubbard", "08061550"));
    }
}
