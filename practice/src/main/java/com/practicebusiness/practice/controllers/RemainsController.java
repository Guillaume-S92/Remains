package com.practicebusiness.practice.controllers;

import com.practicebusiness.practice.entity.Remains;
import com.practicebusiness.practice.service.RemainsService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/remains")
public class RemainsController {

    private final RemainsService remainsService;

    public RemainsController (RemainsService remainsService){
        this.remainsService = remainsService;
    }

    @PostMapping
    public ResponseEntity<Remains> addRemains(@Valid @RequestBody Remains remains){
        Remains response = remainsService.createRemains(remains);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
