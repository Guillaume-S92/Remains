package com.practicebusiness.practice.controllers;


import com.practicebusiness.practice.entity.Remains;
import com.practicebusiness.practice.service.RemainsService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/remains")
public class RemainsController {

    private final RemainsService remainsService;

    public RemainsController( RemainsService remainsService){
        this.remainsService = remainsService;
    }

    @PostMapping
    public ResponseEntity<Remains> createRemains(@Valid @RequestBody Remains remains){
        Remains response = remainsService.NewRemains(remains);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Remains> updatedRemains(@PathVariable Long id,@Valid @RequestBody Remains updatedRemains){
        Remains response = remainsService.updateRemains(id,updatedRemains);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRemains(@PathVariable Long id){
        remainsService.deleteRemains(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Remains>  findById(@PathVariable Long id){
        Remains response = remainsService.findById(id);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<Remains>> getAllRemains(){
        List<Remains> response = remainsService.finallRemains();
        return ResponseEntity.ok(response);
    }




}
