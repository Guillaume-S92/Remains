package com.practicebusiness.practice.controllers;


import com.practicebusiness.practice.entity.Remains;
import com.practicebusiness.practice.service.RemainsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/remains")
public class RemainsController {

    private final RemainsService remainsService;

    public RemainsController(RemainsService remainsService){
        this.remainsService = remainsService;
    }

    @PostMapping
    public ResponseEntity<Remains> createRemains(@RequestBody Remains remains){
        Remains response = remainsService.newRemains(remains);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Remains> getRemainsById(@PathVariable Long id){
        Remains response = remainsService.findById(id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping
    public ResponseEntity<List<Remains>> getAllRemains(){
        List<Remains> remains = remainsService.findAllRemains();
        return ResponseEntity.ok(remains);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRemains(@PathVariable Long id){
        remainsService.deleteRemains(id);

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Remains> updatedRemains(@PathVariable Long id, @RequestBody Remains updatedRemains){
        Remains response = remainsService.updatedRemains(id, updatedRemains);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }






}
